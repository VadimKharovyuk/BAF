package com.example.shop.integration.baf.dto;

import com.example.shop.company.CompanyStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Решение BAF по предприятию. externalId это ID контрагента в BAF
public record CompanyDecisionRequest(
        @NotBlank String edrpou,
        @NotBlank @Size(max = 36) String externalId,
        @NotNull CompanyStatus status
) {

    // вернуть заявку в "не проверено" нельзя
    @AssertTrue(message = "status must not be PENDING")
    public boolean isDecision() {
        return status != CompanyStatus.PENDING;
    }
}
