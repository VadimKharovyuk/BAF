package com.example.shop.integration.baf.service;

import com.example.shop.company.Company;
import com.example.shop.company.Contract;
import com.example.shop.integration.baf.dto.CompanyDecisionRequest;
import com.example.shop.integration.baf.dto.ContractDto;
import com.example.shop.integration.baf.dto.NewCompanyDto;
import com.example.shop.integration.baf.log.IntegrationLog;
import com.example.shop.integration.baf.mapper.BafContractMapper;
import com.example.shop.integration.baf.repository.BafCompanyRepository;
import com.example.shop.repository.CompanyRepository;
import com.example.shop.repository.ContractRepository;
import com.example.shop.repository.IntegrationLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

// Обмен по заявкам: отдать новые, отметить полученные, принять решение
@Service
@RequiredArgsConstructor
public class BafCompanyService {

    private final BafCompanyRepository bafCompanyRepository;
    private final CompanyRepository companyRepository;
    private final IntegrationLogRepository logRepository;
    private final ContractRepository contractRepository;
    private final BafContractMapper contractMapper;

    // Ничего не меняет: если BAF упадёт после получения, заявки придут ему снова
    public List<NewCompanyDto> findNew(int limit) {
        return bafCompanyRepository.findNew(PageRequest.of(0, Math.clamp(limit, 1, 100)));
    }

    // BAF сохранил заявку у себя. Повторный вызов ничего не меняет
    @Transactional
    public void acknowledge(String edrpou) {
        markReceived(find(edrpou));
    }

    // Записывает решение BAF. Повтор того же запроса даёт тот же результат
    @Transactional
    public void decide(CompanyDecisionRequest request) {
        Company company = find(request.edrpou());
        if (companyRepository.existsByExternalIdAndIdNot(request.externalId(), company.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "externalId belongs to another company");
        }
        company.setExternalId(request.externalId());
        company.setStatus(request.status());
        markReceived(company);
        if (request.contract() != null) {
            saveContract(company, request.contract());
        }
        logRepository.save(new IntegrationLog("/api/baf/companies", 1, 1, 0, null));
    }

    // у предприятия один договор: новый заменяет прежний
    private void saveContract(Company company, ContractDto dto) {
        Contract contract = contractRepository.findByCompanyId(company.getId()).orElseGet(Contract::new);
        contract.setCompany(company);
        contractMapper.copyToContract(dto, contract);
        contractRepository.save(contract);
    }

    private Company find(String edrpou) {
        return companyRepository.findByEdrpou(edrpou)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "company not found"));
    }

    // время первого получения не перезаписываем
    private void markReceived(Company company) {
        if (company.getBafReceivedAt() == null) {
            company.setBafReceivedAt(Instant.now());
        }
    }
}
