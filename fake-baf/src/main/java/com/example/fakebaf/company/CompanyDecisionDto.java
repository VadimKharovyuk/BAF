package com.example.fakebaf.company;

// Решение, которое отправляется в магазин. contract есть только у одобренных
public record CompanyDecisionDto(String edrpou, String externalId, BafCompanyStatus status, ContractDto contract) {
}
