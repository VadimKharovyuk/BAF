package com.example.shop.integration.baf.mapper;

import com.example.shop.company.Contract;
import com.example.shop.company.PaymentType;
import com.example.shop.integration.baf.dto.ContractDto;
import org.springframework.stereotype.Component;

// Переносит договор из формата BAF в сущность магазина
@Component
public class BafContractMapper {

    public void copyToContract(ContractDto dto, Contract contract) {
        contract.setNumber(dto.number());
        contract.setValidFrom(dto.validFrom());
        contract.setValidUntil(dto.validUntil());
        contract.setPaymentType(dto.paymentType());
        // при предоплате отсрочки не бывает
        contract.setDeferralDays(dto.paymentType() == PaymentType.DEFERRED ? dto.deferralDays() : 0);
        contract.setCreditLimit(dto.creditLimit());
        contract.setManagerName(dto.manager().name());
        contract.setManagerEmail(dto.manager().email());
        contract.setManagerPhone(dto.manager().phone());
        contract.setManagerPhoto(dto.manager().photo());
        contract.setManagerPhotoType(dto.manager().photoType());
        contract.setFile(dto.file());
    }
}
