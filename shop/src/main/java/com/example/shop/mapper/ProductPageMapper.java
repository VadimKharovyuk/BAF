package com.example.shop.mapper;

import com.example.shop.dto.ProductPage;
import com.example.shop.dto.ProductView;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

// Переводит страницу Spring Data в наш ответ
@Component
public class ProductPageMapper {

    // Берём только то, что нужно странице и API
    public ProductPage toPage(Page<ProductView> result) {
        return new ProductPage(result.getContent(), result.getNumber(),
                result.getTotalPages(), result.getTotalElements());
    }
}
