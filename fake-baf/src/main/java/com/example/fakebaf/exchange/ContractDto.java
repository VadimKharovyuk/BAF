package com.example.fakebaf.exchange;

import com.example.fakebaf.contract.BafContract;
import com.example.fakebaf.contract.PaymentType;
import java.math.BigDecimal;
import java.time.LocalDate;

// Договор, который отправляется в магазин. Массивы байт в JSON становятся строками base64
public record ContractDto(
        String number,
        LocalDate validFrom,
        LocalDate validUntil,
        PaymentType paymentType,
        int deferralDays,
        BigDecimal creditLimit,
        Manager manager,
        byte[] file
) {

    // Закреплённый менеджер
    public record Manager(String name, String email, String phone, byte[] photo, String photoType) {
    }

    public static ContractDto from(BafContract c) {
        return new ContractDto(c.getNumber(), c.getValidFrom(), c.getValidUntil(), c.getPaymentType(),
                c.getDeferralDays(), c.getCreditLimit(),
                new Manager(c.getManagerName(), c.getManagerEmail(), c.getManagerPhone(),
                        c.getManagerPhoto(), c.getManagerPhotoType()),
                c.getFile());
    }
}
