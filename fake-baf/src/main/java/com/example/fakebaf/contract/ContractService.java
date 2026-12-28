package com.example.fakebaf.contract;

import com.example.fakebaf.company.BafCompany;
import com.example.fakebaf.company.BafCompanyRepository;
import com.example.fakebaf.company.BafCompanyStatus;
import com.example.fakebaf.exchange.CompanyExchangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

// Договор: сохранить условия, сформировать PDF и одобрить заявку
@Service
@RequiredArgsConstructor
public class ContractService {

    private final BafCompanyRepository companyRepository;
    private final BafContractRepository contractRepository;
    private final ContractPdfService pdfService;
    private final CompanyExchangeService exchangeService;

    public BafCompany getCompany(String externalId) {
        return companyRepository.findById(externalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // Форма с прежними условиями, а для нового договора со значениями по умолчанию
    public ContractForm formFor(String externalId) {
        ContractForm form = new ContractForm();
        contractRepository.findById(externalId).ifPresent(contract -> {
            form.setValidFrom(contract.getValidFrom());
            form.setValidUntil(contract.getValidUntil());
            form.setPaymentType(contract.getPaymentType());
            form.setDeferralDays(contract.getDeferralDays());
            form.setCreditLimit(contract.getCreditLimit());
            form.setManagerName(contract.getManagerName());
            form.setManagerEmail(contract.getManagerEmail());
            form.setManagerPhone(contract.getManagerPhone());
        });
        return form;
    }

    public void approve(String externalId, ContractForm form) throws IOException {
        BafCompany company = getCompany(externalId);
        BafContract contract = contractRepository.findById(externalId).orElseGet(() -> {
            BafContract created = new BafContract();
            created.setCompanyId(externalId);
            created.setNumber("Д-%06d".formatted(contractRepository.nextNumber()));
            return created;
        });
        contract.setValidFrom(form.getValidFrom());
        contract.setValidUntil(form.getValidUntil());
        contract.setPaymentType(form.getPaymentType());
        contract.setDeferralDays(form.getPaymentType() == PaymentType.DEFERRED ? form.getDeferralDays() : 0);
        contract.setCreditLimit(form.getCreditLimit());
        contract.setManagerName(form.getManagerName().trim());
        contract.setManagerEmail(form.getManagerEmail().trim());
        contract.setManagerPhone(form.getManagerPhone().trim());
        if (form.getPhoto() != null && !form.getPhoto().isEmpty()) {
            contract.setManagerPhoto(form.getPhoto().getBytes());
            contract.setManagerPhotoType(form.photoType());
        }
        contract.setFile(pdfService.render(company, contract));
        contractRepository.save(contract);

        // решение вместе с договором уходит в магазин
        exchangeService.decide(externalId, BafCompanyStatus.APPROVED);
    }
}
