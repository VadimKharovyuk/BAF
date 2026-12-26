package com.example.shop.integration.baf.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

// Пачка товаров от BAF. Сами товары проверяются по одному, поэтому @Valid здесь нет
public record ProductBatchRequest(
        @NotNull
        @Size(max = 500)
        List<BafProductDto> items
) {}
