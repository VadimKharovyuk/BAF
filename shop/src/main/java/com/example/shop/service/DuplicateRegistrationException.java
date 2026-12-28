package com.example.shop.service;

import lombok.Getter;

// Email или ЄДРПОУ уже заняты. field показывает, у какого поля формы вывести сообщение
@Getter
public class DuplicateRegistrationException extends RuntimeException {

    private final String field;

    public DuplicateRegistrationException(String field, String message) {
        super(message);
        this.field = field;
    }
}
