package com.example.fakebaf.product;

import java.math.BigDecimal;

// Строка таблицы товаров: только то, что на ней видно
public record ProductRow(
        String externalId,
        String sku,
        String name,
        String brand,
        BigDecimal price,
        int stock,
        boolean active,
        long version,
        long sentVersion,
        String rejectReason
) {
    // ещё не отправлен в магазин
    public boolean pending() {
        return version > sentVersion;
    }
}
