package com.example.fakebaf.product;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

// Товары BAF: список, поиск, создание и правка
@Service
@RequiredArgsConstructor
public class ProductService {

    private static final int PAGE_SIZE = 20;

    private final BafProductRepository repository;

    public ProductListPage list(String search, int page) {
        Pageable pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE);
        Page<ProductRow> rows = search.isBlank()
                ? repository.findRows(pageable)
                : repository.searchRows(search.trim(), pageable);
        return new ProductListPage(rows.getContent(), rows.getNumber(), rows.getTotalPages(), rows.getTotalElements());
    }

    // Форма с текущими значениями товара
    public ProductForm formFor(String externalId) {
        BafProduct product = get(externalId);
        ProductForm form = new ProductForm();
        form.setSku(product.getSku());
        form.setName(product.getName());
        form.setBrand(product.getBrand());
        form.setPrice(product.getPrice());
        form.setStock(product.getStock());
        form.setActive(product.isActive());
        return form;
    }

    // externalId null означает новый товар
    public boolean isSkuTaken(String sku, String externalId) {
        return externalId == null
                ? repository.existsBySku(sku.trim())
                : repository.existsBySkuAndExternalIdNot(sku.trim(), externalId);
    }

    public void create(ProductForm form) {
        BafProduct product = new BafProduct();
        // постоянный ID товара назначает BAF
        product.setExternalId(UUID.randomUUID().toString());
        save(product, form);
    }

    public void update(String externalId, ProductForm form) {
        save(get(externalId), form);
    }

    private void save(BafProduct product, ProductForm form) {
        product.setSku(form.getSku().trim());
        product.setName(form.getName().trim());
        product.setBrand(form.getBrand() == null || form.getBrand().isBlank() ? null : form.getBrand().trim());
        product.setPrice(form.getPrice());
        product.setStock(form.getStock());
        product.setActive(form.isActive());
        product.markChanged();
        repository.save(product);
    }

    private BafProduct get(String externalId) {
        return repository.findById(externalId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
