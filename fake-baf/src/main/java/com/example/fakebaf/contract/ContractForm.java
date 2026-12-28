package com.example.fakebaf.contract;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

// Форма договора, которую заполняет бухгалтер
@Getter
@Setter
public class ContractForm {

    @NotNull(message = "Вкажіть дату")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate validFrom = LocalDate.now();

    @NotNull(message = "Вкажіть дату")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate validUntil = LocalDate.now().plusYears(1);

    @NotNull
    private PaymentType paymentType = PaymentType.PREPAYMENT;

    @Min(value = 0, message = "Не менше 0")
    private int deferralDays;

    @NotNull(message = "Вкажіть ліміт")
    @DecimalMin(value = "0", message = "Не менше 0")
    @Digits(integer = 10, fraction = 2, message = "Забагато цифр")
    private BigDecimal creditLimit = BigDecimal.ZERO;

    @NotBlank(message = "Вкажіть ПІБ менеджера")
    @Size(max = 255)
    private String managerName;

    @NotBlank(message = "Вкажіть email")
    @Email(message = "Невірний email")
    private String managerEmail;

    @NotBlank(message = "Вкажіть телефон")
    @Size(max = 30, message = "Не більше 30 символів")
    private String managerPhone;

    // необязательно; без нового файла остаётся прежнее фото
    private MultipartFile photo;

    @AssertTrue(message = "Дата закінчення раніше за дату початку")
    public boolean isPeriodCorrect() {
        return validFrom == null || validUntil == null || !validUntil.isBefore(validFrom);
    }

    @AssertTrue(message = "Фото: лише JPEG або PNG")
    public boolean isPhotoAllowed() throws IOException {
        return photo == null || photo.isEmpty() || photoType() != null;
    }

    // тип по первым байтам файла, null если это не картинка
    public String photoType() throws IOException {
        byte[] bytes = photo.getBytes();
        if (bytes.length > 3 && bytes[0] == (byte) 0xFF && bytes[1] == (byte) 0xD8) {
            return "image/jpeg";
        }
        if (bytes.length > 3 && bytes[0] == (byte) 0x89 && bytes[1] == 'P' && bytes[2] == 'N' && bytes[3] == 'G') {
            return "image/png";
        }
        return null;
    }
}
