package com.example.shop.repository;

import com.example.shop.dto.ProductView;
import com.example.shop.product.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// Доступ к таблице product. save, findById и другие методы даёт JpaRepository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Поиск товара по ID из BAF: так решаем, создавать или обновлять
    Optional<Product> findByExternalId(String externalId);

    // Страница активных товаров, у которых название или артикул содержит строку поиска.
    // Пустая строка подходит всем. Читаются только колонки для ProductView
    @Query("""
            select new com.example.shop.dto.ProductView(
                p.sku, p.name, p.brand, p.price, p.currency, p.stock)
            from Product p
            where p.active = true
              and (lower(p.name) like lower(concat('%', :search, '%'))
                   or lower(p.sku) like lower(concat('%', :search, '%')))
            order by p.externalId
            """)
    Page<ProductView> searchActive(@Param("search") String search, Pageable pageable);
}
