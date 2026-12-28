package com.example.fakebaf.exchange;

import com.example.fakebaf.product.BafProduct;
import com.example.fakebaf.product.BafProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Limit;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestClientException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Отправка изменённых товаров в магазин.
// synchronized: расписание и кнопка не должны слать одно и то же одновременно
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductExchangeService {

    // больше 500 магазин не принимает
    private static final int BATCH_SIZE = 500;

    private final BafProductRepository repository;
    private final ShopClient shopClient;
    private final TransactionTemplate transaction;

    // Шлёт пачки, пока очередь не опустеет. Если магазин недоступен, повторим в следующий раз
    @Scheduled(fixedDelayString = "${shop.product-interval}")
    public synchronized void sendProducts() {
        List<BafProduct> batch = repository.findPending(Limit.of(BATCH_SIZE));
        while (!batch.isEmpty()) {
            try {
                send(batch);
            } catch (RestClientException e) {
                log.warn("Товары не отправлены: {}", e.getMessage());
                return;
            }
            batch = repository.findPending(Limit.of(BATCH_SIZE));
        }
    }

    // sent_version меняется только после успешного ответа
    private void send(List<BafProduct> batch) {
        ProductBatchResultDto result = shopClient.sendProducts(
                new ProductBatchDto(batch.stream().map(ProductDto::from).toList()));

        Map<String, String> reasons = new HashMap<>();
        for (ProductBatchResultDto.Rejected rejected : result.rejected()) {
            reasons.put(rejected.externalId(), shorten(rejected.reason()));
        }
        transaction.executeWithoutResult(status -> batch.forEach(product -> repository.markSent(
                product.getExternalId(), product.getVersion(), reasons.get(product.getExternalId()))));

        log.info("Отправлено товаров: {}, магазин принял {}, отклонил {}",
                result.received(), result.accepted(), result.rejected().size());
    }

    private String shorten(String reason) {
        return reason.length() > 500 ? reason.substring(0, 500) : reason;
    }
}
