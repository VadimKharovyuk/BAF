package com.example.shop.dto;

import java.math.BigDecimal;

// То, что видит покупатель. Заполняется прямо запросом из базы (проекция),
// сущность Product при этом не загружается
public record ProductView(
        String sku,
        String name,
        String brand,
        BigDecimal price,
        String currency,
        // пока равен остатку от BAF: резерв под заказы появится вместе с заказами
        Integer stock
) {}
