package com.example.shop.dto;

import com.example.shop.company.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDate;

// Условия договора для кабинета. Без файлов: они скачиваются отдельными запросами
public record ContractView(
        String number,
        LocalDate validFrom,
        LocalDate validUntil,
        PaymentType paymentType,
        int deferralDays,
        BigDecimal creditLimit,
        String managerName,
        String managerEmail,
        String managerPhone,
        String managerPhotoType
) {

    public boolean expired() {
        return validUntil.isBefore(LocalDate.now());
    }

    public boolean hasManagerPhoto() {
        return managerPhotoType != null;
    }
}
