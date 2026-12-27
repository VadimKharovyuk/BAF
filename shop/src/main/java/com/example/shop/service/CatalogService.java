package com.example.shop.service;

import com.example.shop.dto.ProductPage;
import com.example.shop.dto.ProductView;
import com.example.shop.mapper.ProductPageMapper;
import com.example.shop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

// Каталог для покупателя. Им пользуются и HTML-страница, и JSON API
@Service
@RequiredArgsConstructor
public class CatalogService {

    // товаров на странице. Клиент это число не задаёт, чтобы нельзя было запросить все сразу
    private static final int PAGE_SIZE = 50;

    private final ProductRepository productRepository;
    private final ProductPageMapper pageMapper;

    // Страница активных товаров; search может быть null или пустым, тогда все
    public ProductPage findProducts(String search, int page) {
        Page<ProductView> result = productRepository.searchActive(
                search == null ? "" : search.trim(),
                PageRequest.of(Math.max(page, 0), PAGE_SIZE));

        return pageMapper.toPage(result);
    }
}
