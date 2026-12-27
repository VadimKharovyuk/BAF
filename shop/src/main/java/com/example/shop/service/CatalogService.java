package com.example.shop.service;

import com.example.shop.dto.ProductPage;
import com.example.shop.mapper.ProductPageMapper;
import com.example.shop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Список товаров каталога. Поиск живёт отдельно, в ProductSearchService
@Service
@RequiredArgsConstructor
public class CatalogService {

    private final ProductRepository productRepository;
    private final ProductPageMapper pageMapper;

    // Страница всех активных товаров
    public ProductPage findProducts(int page) {
        return pageMapper.toPage(productRepository.findActive(Paging.of(page)));
    }
}
