package com.example.fakebaf.exchange;

import com.example.fakebaf.product.BafProduct;

import java.math.BigDecimal;
import java.time.Instant;

// Товар, который отправляется в магазин
public record ProductDto(
        String externalId,
        String sku,
        String name,
        String brand,
        BigDecimal price,
        String currency,
        int stock,
        boolean active,
        Instant updatedAt
) {
    public static ProductDto from(BafProduct p) {
        return new ProductDto(p.getExternalId(), p.getSku(), p.getName(), p.getBrand(), p.getPrice(),
                p.getCurrency(), p.getStock(), p.isActive(), p.getUpdatedAt());
    }
}
