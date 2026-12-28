package com.example.fakebaf.exchange;

import com.example.fakebaf.company.BafCompanyStatus;

// Решение, которое отправляется в магазин. contract есть только у одобренных
public record CompanyDecisionDto(String edrpou, String externalId, BafCompanyStatus status, ContractDto contract) {
}
