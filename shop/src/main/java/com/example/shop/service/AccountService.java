package com.example.shop.service;

import com.example.shop.dto.AccountView;
import com.example.shop.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Личный кабинет клиента
@Service
@RequiredArgsConstructor
public class AccountService {

    private final AppUserRepository userRepository;

    // Читается из базы каждый раз: статус заявки меняет BAF, пока клиент уже вошёл
    public AccountView getAccount(Long userId) {
        return userRepository.findAccount(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
