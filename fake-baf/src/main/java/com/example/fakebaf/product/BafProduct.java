package com.example.fakebaf.product;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;

// Товар в BAF, таблица baf_product
@Entity
@Table(name = "baf_product")
@Getter
@Setter
public class BafProduct {

    @Id
    @Column(name = "external_id", length = 36)
    private String externalId;

    @Column(nullable = false, unique = true, length = 64)
    private String sku;

    @Column(nullable = false)
    private String name;

    @Column(length = 100)
    private String brand;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(nullable = false, length = 3)
    private String currency = "UAH";

    @Column(nullable = false)
    private int stock;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(nullable = false)
    private long version;

    // Эти два поля меняет только отправка (запросом markSent).
    // updatable = false: сохранение формы не затрёт их старыми значениями
    @Column(name = "sent_version", nullable = false, updatable = false)
    private long sentVersion;

    @Column(name = "reject_reason", length = 500, updatable = false)
    private String rejectReason;

    // любое изменение товара: новая дата и новая версия, чтобы он ушёл в магазин
    public void markChanged() {
        updatedAt = Instant.now();
        version++;
    }
}
