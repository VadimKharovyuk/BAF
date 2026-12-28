package com.example.shop.company;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

// Предприятие-клиент, таблица company
@Entity
@Table(name = "company")
@Getter
@Setter
public class Company {

    @Id
    @Setter(AccessLevel.NONE)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID контрагента в BAF, пусто до проверки
    @Column(name = "external_id", unique = true, length = 36)
    private String externalId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true, length = 10)
    private String edrpou;

    @Column(name = "legal_address", nullable = false, length = 500)
    private String legalAddress;

    @Column(nullable = false, length = 29)
    private String iban;

    @Column(name = "vat_payer", nullable = false)
    private boolean vatPayer;

    @Column(length = 12)
    private String ipn;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CompanyStatus status = CompanyStatus.PENDING;

    // когда BAF подтвердил получение заявки
    @Column(name = "baf_received_at")
    private Instant bafReceivedAt;

    @CreationTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Setter(AccessLevel.NONE)
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}
