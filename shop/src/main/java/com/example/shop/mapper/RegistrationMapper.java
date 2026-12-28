package com.example.shop.mapper;

import com.example.shop.company.Company;
import com.example.shop.dto.RegistrationForm;
import com.example.shop.user.AppUser;
import org.springframework.stereotype.Component;

// Раскладывает форму регистрации на предприятие и пользователя.
// Роль CLIENT и статус PENDING стоят в сущностях по умолчанию, из формы они не берутся
@Component
public class RegistrationMapper {

    public Company toCompany(RegistrationForm form) {
        Company company = new Company();
        company.setName(form.getName());
        company.setEdrpou(form.getEdrpou());
        company.setLegalAddress(form.getLegalAddress());
        company.setIban(form.getIban());
        company.setVatPayer(form.isVatPayer());
        company.setIpn(form.isVatPayer() ? form.getIpn() : null);
        return company;
    }

    public AppUser toUser(RegistrationForm form, Company company, String passwordHash) {
        AppUser user = new AppUser();
        user.setEmail(form.getEmail());
        user.setPasswordHash(passwordHash);
        user.setFullName(form.getFullName());
        user.setPhone(form.getPhone());
        user.setCompany(company);
        return user;
    }
}
