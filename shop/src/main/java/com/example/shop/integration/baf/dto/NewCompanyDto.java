package com.example.shop.integration.baf.dto;

import java.time.Instant;

// Заявка на регистрацию, как её получает BAF: реквизиты и контактное лицо. Пароля здесь нет
public record NewCompanyDto(
        String edrpou,
        String name,
        String legalAddress,
        String iban,
        boolean vatPayer,
        String ipn,
        String contactName,
        String email,
        String phone,
        Instant createdAt
) {
}
