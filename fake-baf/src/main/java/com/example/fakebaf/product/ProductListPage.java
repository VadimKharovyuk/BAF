package com.example.fakebaf.product;

import java.util.List;

// Одна страница таблицы товаров. page считается с нуля
public record ProductListPage(List<ProductRow> items, int page, int totalPages, long totalItems) {
}
