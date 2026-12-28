package com.example.shop.web;

import com.example.shop.dto.ProductPage;
import com.example.shop.security.ShopUserDetails;
import com.example.shop.service.CatalogService;
import com.example.shop.service.PriceVisibilityService;
import com.example.shop.service.ProductSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Тот же каталог в JSON, без ключа. Цены только в сессии клиента одобренной фирмы
@RestController
@RequiredArgsConstructor
public class CatalogApiController {

    private final CatalogService catalogService;
    private final ProductSearchService searchService;
    private final PriceVisibilityService priceVisibility;

    // GET /api/products?search=&page=0
    @GetMapping("/api/products")
    public ProductPage products(@RequestParam(required = false) String search,
                                          @RequestParam(defaultValue = "0") int page,
                                @AuthenticationPrincipal ShopUserDetails user) {
        ProductPage productPage = search == null || search.isBlank()
                ? catalogService.findProducts(page)
                : searchService.search(search, page);
        return priceVisibility.forViewer(productPage, user);
    }
}
