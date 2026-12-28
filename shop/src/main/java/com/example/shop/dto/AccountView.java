package com.example.shop.dto;

import com.example.shop.company.CompanyStatus;

// Данные личного кабинета: контактное лицо и реквизиты его предприятия
public record AccountView(
        String fullName,
        String email,
        String phone,
        String companyName,
        String edrpou,
        String legalAddress,
        String iban,
        boolean vatPayer,
        String ipn,
        CompanyStatus status
) {
}
