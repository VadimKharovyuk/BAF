package com.example.fakebaf.company;

import java.time.Instant;

// Заявка, как её отдаёт магазин
public record ShopCompanyDto(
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
