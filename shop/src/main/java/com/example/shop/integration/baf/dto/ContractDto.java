package com.example.shop.integration.baf.dto;

import com.example.shop.company.PaymentType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

// Договор в формате BAF. file это PDF, в JSON передаётся строкой base64
public record ContractDto(
        @NotBlank @Size(max = 50) String number,
        @NotNull LocalDate validFrom,
        @NotNull LocalDate validUntil,
        @NotNull PaymentType paymentType,
        @Min(0) int deferralDays,
        @NotNull @DecimalMin("0") @Digits(integer = 10, fraction = 2) BigDecimal creditLimit,
        @NotNull @Valid ManagerDto manager,
        @NotNull @Size(min = 5, max = 5_000_000) byte[] file
) {

    @AssertTrue(message = "validUntil is before validFrom")
    public boolean isPeriodCorrect() {
        return validFrom == null || validUntil == null || !validUntil.isBefore(validFrom);
    }

    // файл проверяем по первым байтам, а не на слово
    @AssertTrue(message = "file is not a PDF")
    public boolean isPdf() {
        return file == null || new String(file, 0, Math.min(file.length, 4)).equals("%PDF");
    }
}
