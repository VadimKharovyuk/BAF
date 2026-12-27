package com.example.shop.integration.baf.controller;

import com.example.shop.integration.baf.dto.ProductBatchRequest;
import com.example.shop.integration.baf.dto.ProductBatchResponse;
import com.example.shop.integration.baf.service.BafProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Адрес, на который BAF присылает товары. Решений не принимает, всё делает сервис
@RestController
@RequestMapping("/api/baf/products")
@RequiredArgsConstructor
public class BafProductController {

    private final BafProductService productService;

    // Принимает пачку товаров и возвращает, сколько принято и что отклонено
    // @Valid проверяет только саму пачку: есть items и их не больше 500
    @PostMapping
    public ProductBatchResponse importProducts(@Valid @RequestBody ProductBatchRequest request) {
        return productService.importProducts(request.items());
    }
}
