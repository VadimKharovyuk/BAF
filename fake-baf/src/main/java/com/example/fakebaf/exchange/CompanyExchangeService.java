package com.example.fakebaf.exchange;

import com.example.fakebaf.company.BafCompany;
import com.example.fakebaf.company.BafCompanyRepository;
import com.example.fakebaf.company.BafCompanyStatus;
import com.example.fakebaf.contract.BafContractRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.util.UUID;

// Обмен заявками с магазином и решения бухгалтера.
// Методы synchronized: планировщик и кнопки дашборда не должны менять одну заявку одновременно.
// Если магазин недоступен, пишем в лог и повторяем в следующий раз
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyExchangeService {

    private final BafCompanyRepository repository;
    private final ShopClient shopClient;
    private final BafContractRepository contractRepository;

    // Полный цикл: забрать новые, подтвердить, дослать решения
    @Scheduled(fixedDelayString = "${shop.poll-interval}")
    public synchronized void exchange() {
        receiveNew();
        sendAcknowledgements();
        sendDecisions();
    }

    // Бухгалтер нажал кнопку. Решение отправляется сразу, а при неудаче по расписанию
    public synchronized void decide(String externalId, BafCompanyStatus status) {
        BafCompany company = repository.findById(externalId).orElseThrow();
        company.setStatus(status);
        company.setDecisionSent(false);
        repository.save(company);
        sendDecisions();
    }

    private void receiveNew() {
        try {
            for (ShopCompanyDto dto : shopClient.findNewCompanies()) {
                save(dto);
            }
        } catch (RestClientException e) {
            log.warn("Не удалось забрать заявки: {}", e.getMessage());
        }
    }

    // Предприятие с таким кодом уже есть: второй раз не создаём, но заново подтверждаем и шлём решение
    private void save(ShopCompanyDto dto) {
        BafCompany company = repository.findByEdrpou(dto.edrpou()).orElseGet(() -> {
            BafCompany created = new BafCompany();
            created.setExternalId(UUID.randomUUID().toString());
            created.setEdrpou(dto.edrpou());
            return created;
        });
        company.setName(dto.name());
        company.setLegalAddress(dto.legalAddress());
        company.setIban(dto.iban());
        company.setVatPayer(dto.vatPayer());
        company.setIpn(dto.ipn());
        company.setContactName(dto.contactName());
        company.setEmail(dto.email());
        company.setPhone(dto.phone());
        company.setRegisteredAt(dto.createdAt());
        company.setAcknowledged(false);
        company.setDecisionSent(false);
        repository.save(company);
    }

    // Ошибка по одной заявке не мешает остальным
    private void sendAcknowledgements() {
        for (BafCompany company : repository.findByAcknowledgedFalse()) {
            try {
                shopClient.acknowledgeCompany(company.getEdrpou());
                company.setAcknowledged(true);
                repository.save(company);
            } catch (RestClientException e) {
                log.warn("Ack по {} не прошёл: {}", company.getEdrpou(), e.getMessage());
            }
        }
    }

    // договор отправляется вместе с одобрением; при отказе и блокировке не нужен
    private ContractDto contractOf(BafCompany company) {
        if (company.getStatus() != BafCompanyStatus.APPROVED) {
            return null;
        }
        return contractRepository.findById(company.getExternalId()).map(ContractDto::from).orElse(null);
    }

    private void sendDecisions() {
        for (BafCompany company : repository.findByStatusNotAndDecisionSentFalse(BafCompanyStatus.PENDING)) {
            try {
                shopClient.sendDecision(new CompanyDecisionDto(
                        company.getEdrpou(), company.getExternalId(), company.getStatus(), contractOf(company)));
                company.setDecisionSent(true);
                repository.save(company);
            } catch (RestClientException e) {
                log.warn("Решение по {} не доставлено: {}", company.getEdrpou(), e.getMessage());
            }
        }
    }
}
