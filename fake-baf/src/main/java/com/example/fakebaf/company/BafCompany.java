package com.example.fakebaf.company;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

// Контрагент в BAF, таблица baf_company
@Entity
@Table(name = "baf_company")
@Getter
@Setter
public class BafCompany {

    @Id
    @Column(name = "external_id", length = 36)
    private String externalId;

    @Column(nullable = false, unique = true, length = 10)
    private String edrpou;

    @Column(nullable = false)
    private String name;

    @Column(name = "legal_address", nullable = false, length = 500)
    private String legalAddress;

    @Column(nullable = false, length = 29)
    private String iban;

    @Column(name = "vat_payer", nullable = false)
    private boolean vatPayer;

    @Column(length = 12)
    private String ipn;

    @Column(name = "contact_name", nullable = false)
    private String contactName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, length = 30)
    private String phone;

    @Column(name = "registered_at", nullable = false)
    private Instant registeredAt;

    @CreationTimestamp
    @Column(name = "received_at", nullable = false, updatable = false)
    private Instant receivedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private BafCompanyStatus status = BafCompanyStatus.PENDING;

    @Column(nullable = false)
    private boolean acknowledged;

    @Column(name = "decision_sent", nullable = false)
    private boolean decisionSent;
}
