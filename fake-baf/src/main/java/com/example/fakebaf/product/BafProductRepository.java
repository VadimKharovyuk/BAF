package com.example.fakebaf.product;

import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

// Доступ к таблице baf_product
public interface BafProductRepository extends JpaRepository<BafProduct, String> {

    boolean existsBySkuAndExternalIdNot(String sku, String externalId);

    boolean existsBySku(String sku);

    // Страница всех товаров, только колонки для таблицы
    @Query("""
            select new com.example.fakebaf.product.ProductRow(
                p.externalId, p.sku, p.name, p.brand, p.price, p.stock, p.active,
                p.version, p.sentVersion, p.rejectReason)
            from BafProduct p
            order by p.sku
            """)
    Page<ProductRow> findRows(Pageable pageable);

    // То же с поиском по артикулу, названию и бренду
    @Query("""
            select new com.example.fakebaf.product.ProductRow(
                p.externalId, p.sku, p.name, p.brand, p.price, p.stock, p.active,
                p.version, p.sentVersion, p.rejectReason)
            from BafProduct p
            where lower(p.name) like lower(concat('%', :search, '%'))
               or lower(p.sku) like lower(concat('%', :search, '%'))
               or lower(p.brand) like lower(concat('%', :search, '%'))
            order by p.sku
            """)
    Page<ProductRow> searchRows(@Param("search") String search, Pageable pageable);

    // очередная пачка изменённых товаров
    @Query("select p from BafProduct p where p.version > p.sentVersion order by p.externalId")
    List<BafProduct> findPending(Limit limit);

    // Отмечает ту версию, которая ушла. Если товар успели изменить, он останется в очереди.
    // reason не null: магазин товар отклонил
    @Modifying
    @Query("""
            update BafProduct p set p.sentVersion = :version, p.rejectReason = :reason
            where p.externalId = :externalId
            """)
    void markSent(@Param("externalId") String externalId, @Param("version") long version,
                  @Param("reason") String reason);
}
