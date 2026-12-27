package com.example.shop.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

// Общие правила постраничного вывода для каталога и поиска
final class Paging {

    // товаров на странице. Клиент это число не задаёт, чтобы нельзя было запросить все сразу
    private static final int PAGE_SIZE = 10;

    private Paging() {
    }

    // Страница с нуля; отрицательный номер считается первой
    static Pageable of(int page) {
        return PageRequest.of(Math.max(page, 0), PAGE_SIZE);
    }
}
