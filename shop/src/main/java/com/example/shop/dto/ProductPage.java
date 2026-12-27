package com.example.shop.dto;

import java.io.Serializable;
import java.util.List;

// Одна страница каталога. page считается с нуля.
// Тип элементов указан прямо здесь (без дженериков), чтобы объект было просто положить в кеш
public record ProductPage(
        List<ProductView> items,
        int page,
        int totalPages,
        long totalItems
){}
