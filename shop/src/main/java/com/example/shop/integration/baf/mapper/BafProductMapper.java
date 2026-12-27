package com.example.shop.integration.baf.mapper;

import com.example.shop.integration.baf.dto.BafProductDto;
import com.example.shop.product.Product;
import org.springframework.stereotype.Component;

import java.time.temporal.ChronoUnit;

// Переводит товар из формата BAF в нашу сущность
@Component
public class BafProductMapper {

    // Переносит данные BAF в товар: и в новый, и в уже существующий.
    // Вызывать только после проверки dto
    public void copyToProduct(BafProductDto dto, Product product) {
        product.setExternalId(dto.externalId());
        product.setSku(dto.sku());
        product.setName(dto.name());
        product.setBrand(dto.brand());
        product.setPrice(dto.price());
        product.setCurrency(dto.currency());
        product.setStock(dto.stock());
        product.setActive(dto.active());
        product.setSourceUpdatedAt(dto.updatedAt().truncatedTo(ChronoUnit.MICROS));
    }
}
