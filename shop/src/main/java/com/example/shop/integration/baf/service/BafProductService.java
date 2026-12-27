package com.example.shop.integration.baf.service;

import com.example.shop.integration.baf.dto.BafProductDto;
import com.example.shop.integration.baf.dto.ProductBatchResponse;
import com.example.shop.integration.baf.dto.RejectedProduct;
import com.example.shop.integration.baf.log.IntegrationLog;
import com.example.shop.integration.baf.mapper.BafProductMapper;
import com.example.shop.product.Product;
import com.example.shop.repository.IntegrationLogRepository;
import com.example.shop.repository.ProductRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Бизнес-логика приёма товаров: отклонить, создать, обновить или пропустить
@Slf4j
@Service
@RequiredArgsConstructor
public class BafProductService {

    private static final String ENDPOINT = "/api/baf/products";

    private final ProductRepository productRepository;
    private final IntegrationLogRepository logRepository;
    private final BafProductMapper mapper;
    private final Validator validator;

    // Здесь специально нет @Transactional: каждый товар сохраняется отдельно,
    // и ошибка в одном не отменяет остальные
    public ProductBatchResponse importProducts(List<BafProductDto> items) {
        int accepted = 0;
        List<RejectedProduct> rejected = new ArrayList<>();

        for (BafProductDto dto : items) {
            if (dto == null) {
                rejected.add(new RejectedProduct(null, "item is null"));
                continue;
            }
            String errors = validate(dto);
            if (!errors.isEmpty()) {
                rejected.add(new RejectedProduct(dto.externalId(), errors));
                continue;
            }
            try {
                if (saveIfNotOutdated(dto)) {
                    accepted++;
                }
            } catch (DataIntegrityViolationException e) {
                // база отклонила именно этот товар. Остальные ошибки (например, база недоступна)
                // не ловим: BAF получит 500 и повторит всю пачку
                log.warn("Product {} rejected by database", dto.externalId(), e);
                rejected.add(new RejectedProduct(dto.externalId(), "rejected by database"));
            }
        }
        writeLog(items.size(), accepted, rejected);
        return new ProductBatchResponse(items.size(), accepted, rejected);
    }

    // Пишет в журнал одну строку с итогом всей пачки
    private void writeLog(int received, int accepted, List<RejectedProduct> rejected) {
        String errorText = rejected.isEmpty() ? null : rejected.stream()
                .map(r -> r.externalId() + ": " + r.reason())
                .collect(Collectors.joining("\n"));
        logRepository.save(new IntegrationLog(ENDPOINT, received, accepted, rejected.size(), errorText));
    }

    // Проверяет один товар по аннотациям в BafProductDto.
    // Пустая строка означает, что ошибок нет
    private String validate(BafProductDto dto) {
        return validator.validate(dto).stream()
                .map(ConstraintViolation::getMessage)
                .sorted()
                .collect(Collectors.joining("; "));
    }

    // Создаёт или обновляет товар.
    // false: в магазине уже более свежие данные, ничего не меняли
    private boolean saveIfNotOutdated(BafProductDto dto) {
        Product product = productRepository.findByExternalId(dto.externalId())
                .orElseGet(Product::new);

        // PostgreSQL хранит время с точностью до микросекунд, сравниваем с той же точностью
        if (product.getSourceUpdatedAt() != null
                && product.getSourceUpdatedAt().isAfter(dto.updatedAt().truncatedTo(ChronoUnit.MICROS))) {
            return false;
        }
        mapper.copyToProduct(dto, product);
        productRepository.save(product);
        return true;
    }
}
