package com.example.shop.repository;

import com.example.shop.product.Product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Доступ к таблице product. save, findById и другие методы даёт JpaRepository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Поиск товара по ID из BAF: так решаем, создавать или обновлять
    Optional<Product> findByExternalId(String externalId);
}
