package com.example.shop.service;

import com.example.shop.dto.ProductPage;
import com.example.shop.mapper.ProductPageMapper;
import com.example.shop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Поиск товаров: всё, что касается того, КАК мы ищем
@Service
@RequiredArgsConstructor
public class ProductSearchService {

    private final ProductRepository productRepository;
    private final ProductPageMapper pageMapper;

    // Страница активных товаров по артикулу, названию или бренду.
    // search не должен быть пустым: пустой запрос контроллер отдаёт каталогу
    public ProductPage search(String search, int page) {
        return pageMapper.toPage(productRepository.searchActive(search.trim(), Paging.of(page)));
    }
}
