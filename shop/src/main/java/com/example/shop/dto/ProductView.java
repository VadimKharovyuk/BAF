package com.example.shop.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

// Товар для показа покупателю. Если цены скрыты, price, currency и stock равны null
// и в JSON не попадают
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductView(
        String sku,
        String name,
        String brand,
        BigDecimal price,
        String currency,
        Integer stock,
        boolean inStock
) {

    // Этим конструктором пользуются запросы к базе
    public ProductView(String sku, String name, String brand, BigDecimal price, String currency, Integer stock) {
        this(sku, name, brand, price, currency, stock, stock > 0);
    }

    // Копия для тех, кому цены не положены: остаётся только "есть или нет"
    public ProductView withoutPrice() {
        return new ProductView(sku, name, brand, null, null, null, inStock);
    }
}
