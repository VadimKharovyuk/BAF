package com.example.fakebaf.product;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// Форма товара: создание и правка
@Getter
@Setter
public class ProductForm {

    @NotBlank(message = "Вкажіть артикул")
    @Size(max = 64, message = "Не більше 64 символів")
    private String sku;

    @NotBlank(message = "Вкажіть назву")
    @Size(max = 255, message = "Не більше 255 символів")
    private String name;

    @Size(max = 100, message = "Не більше 100 символів")
    private String brand;

    @NotNull(message = "Вкажіть ціну")
    @DecimalMin(value = "0", message = "Не менше 0")
    @Digits(integer = 10, fraction = 2, message = "Не більше 2 знаків після коми")
    private BigDecimal price;

    @NotNull(message = "Вкажіть залишок")
    @Min(value = 0, message = "Не менше 0")
    private Integer stock;

    private boolean active = true;
}
