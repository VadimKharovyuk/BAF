package com.example.fakebaf.exchange;

import java.util.List;

// Пачка товаров для POST /api/baf/products
public record ProductBatchDto(List<ProductDto> items) {
}
