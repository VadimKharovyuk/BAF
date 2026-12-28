package com.example.shop.service;

import com.example.shop.company.Company;
import com.example.shop.dto.RegistrationForm;
import com.example.shop.mapper.RegistrationMapper;
import com.example.shop.repository.AppUserRepository;
import com.example.shop.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Регистрация предприятия и его первого пользователя
@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final CompanyRepository companyRepository;
    private final AppUserRepository userRepository;
    private final RegistrationMapper mapper;
    private final PasswordEncoder passwordEncoder;

    // Сохраняется всё или ничего: предприятия без пользователя не останется
    @Transactional
    public void register(RegistrationForm form) {
        if (userRepository.existsByEmail(form.getEmail())) {
            throw new DuplicateRegistrationException("email", "Користувач з таким email вже є");
        }
        // по коду предприятия к чужой фирме не присоединяем: иначе чужой человек увидел бы цены и долг
        if (companyRepository.existsByEdrpou(form.getEdrpou())) {
            throw new DuplicateRegistrationException("edrpou",
                    "Підприємство вже зареєстроване, зверніться до вашого менеджера");
        }
        Company company = companyRepository.save(mapper.toCompany(form));
        String passwordHash = passwordEncoder.encode(form.getPassword());
        userRepository.save(mapper.toUser(form, company, passwordHash));
    }
}
