package com.example.shop.order;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

// Заказ покупателя, таблица customer_order (слово order в SQL занято)
@Entity
@Table(name = "customer_order")
@Getter
@Setter
public class CustomerOrder {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String number;

    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(nullable = false, length = 30)
    private String phone;

    // строкой, а не номером: перестановка констант не испортит данные
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status = OrderStatus.NEW;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    @CreationTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "exported_at")
    private Instant exportedAt;

    @Column(name = "baf_document_id", length = 100)
    private String bafDocumentId;

    // позиции сохраняются вместе с заказом
    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items = new ArrayList<>();

    // Добавляет позицию и сразу связывает её с этим заказом
    public void addItem(OrderItem item) {
        item.setOrder(this);
        items.add(item);
    }
}
