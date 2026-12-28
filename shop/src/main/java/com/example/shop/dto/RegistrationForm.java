package com.example.shop.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

// Поля формы регистрации. Обычный класс, а не record: Thymeleaf заполняет его по одному полю
// и возвращает на страницу то, что ввёл человек. Сеттеры убирают лишнее до проверок
@Getter
public class RegistrationForm {

    @NotBlank(message = "Вкажіть назву підприємства")
    @Size(max = 255, message = "Не більше 255 символів")
    private String name = "";

    @Pattern(regexp = "\\d{8}|\\d{10}", message = "ЄДРПОУ: 8 цифр, РНОКПП: 10 цифр")
    private String edrpou = "";

    @NotBlank(message = "Вкажіть юридичну адресу")
    @Size(max = 500, message = "Не більше 500 символів")
    private String legalAddress = "";

    @Pattern(regexp = "UA\\d{27}", message = "IBAN: UA та 27 цифр")
    private String iban = "";

    @Setter
    private boolean vatPayer;

    private String ipn = "";

    @NotBlank(message = "Вкажіть ПІБ")
    @Size(max = 255, message = "Не більше 255 символів")
    private String fullName = "";

    @Pattern(regexp = "\\+?\\d{10,15}", message = "Телефон: від 10 до 15 цифр")
    private String phone = "";

    @NotBlank(message = "Вкажіть email")
    @Email(message = "Невірний email")
    @Size(max = 255, message = "Не більше 255 символів")
    private String email = "";

    @Size(min = 8, message = "Пароль: щонайменше 8 символів")
    private String password = "";

    private String passwordRepeat = "";

    // ІПН нужен только плательщику ПДВ
    @AssertTrue(message = "ІПН платника ПДВ: 10 або 12 цифр")
    public boolean isIpnCorrect() {
        return !vatPayer || ipn.matches("\\d{10}|\\d{12}");
    }

    // BCrypt принимает не больше 72 байт, а кириллическая буква занимает два
    @AssertTrue(message = "Пароль задовгий")
    public boolean isPasswordNotTooLong() {
        return password.getBytes(StandardCharsets.UTF_8).length <= 72;
    }

    @AssertTrue(message = "Паролі не збігаються")
    public boolean isPasswordRepeated() {
        return password.equals(passwordRepeat);
    }

    public void setName(String name) {
        this.name = trim(name);
    }

    public void setEdrpou(String edrpou) {
        this.edrpou = trim(edrpou);
    }

    public void setLegalAddress(String legalAddress) {
        this.legalAddress = trim(legalAddress);
    }

    // IBAN часто копируют группами по четыре символа
    public void setIban(String iban) {
        this.iban = trim(iban).replace(" ", "").toUpperCase(Locale.ROOT);
    }

    public void setIpn(String ipn) {
        this.ipn = trim(ipn);
    }

    public void setFullName(String fullName) {
        this.fullName = trim(fullName);
    }

    // из "+38 (050) 123-45-67" получается "+380501234567"
    public void setPhone(String phone) {
        this.phone = trim(phone).replaceAll("[\\s()-]", "");
    }

    // email это логин, поэтому всегда в нижнем регистре
    public void setEmail(String email) {
        this.email = trim(email).toLowerCase(Locale.ROOT);
    }

    // пробелы в пароле не трогаем
    public void setPassword(String password) {
        this.password = password == null ? "" : password;
    }

    public void setPasswordRepeat(String passwordRepeat) {
        this.passwordRepeat = passwordRepeat == null ? "" : passwordRepeat;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
