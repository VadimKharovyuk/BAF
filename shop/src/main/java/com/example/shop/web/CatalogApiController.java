package com.example.shop.web;

import com.example.shop.dto.ProductPage;
import com.example.shop.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Тот же каталог в JSON, без ключа
@RestController
@RequiredArgsConstructor
public class CatalogApiController {

    private final CatalogService catalogService;

    // GET /api/products?search=&page=0
    @GetMapping("/api/products")
    public ProductPage products(@RequestParam(required = false) String search,
                                          @RequestParam(defaultValue = "0") int page) {
        return catalogService.findProducts(search, page);
    }
}
