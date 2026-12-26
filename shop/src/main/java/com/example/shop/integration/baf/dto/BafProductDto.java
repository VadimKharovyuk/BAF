package com.example.shop.integration.baf.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;

// Один товар в том виде, в каком его присылает BAF
public record BafProductDto(

        @NotBlank(message = "externalId is required")
        @Size(max = 36, message = "externalId is longer than 36")
        String externalId,

        @NotBlank(message = "sku is required")
        @Size(max = 64, message = "sku is longer than 64")
        String sku,

        @NotBlank(message = "name is required")
        @Size(max = 255, message = "name is longer than 255")
        String name,

        @Size(max = 100, message = "brand is longer than 100")
        String brand,

        @NotNull(message = "price is required")
        @DecimalMin(value = "0", message = "price must be >= 0")
        @Digits(integer = 10, fraction = 2, message = "price has too many digits")
        BigDecimal price,

        @NotNull(message = "currency is required")
        @Pattern(regexp = "[A-Z]{3}", message = "currency must be 3 capital letters")
        String currency,

        @NotNull(message = "stock is required")
        @Min(value = 0, message = "stock must be >= 0")
        Integer stock,

        @NotNull(message = "active is required")
        Boolean active,

        @NotNull(message = "updatedAt is required")
        Instant updatedAt
) {}
