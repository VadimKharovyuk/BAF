package com.example.fakebaf.contract;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

// Договор в BAF, таблица baf_contract
@Entity
@Table(name = "baf_contract")
@Getter
@Setter
public class BafContract {

    @Id
    @Column(name = "company_id", length = 36)
    private String companyId;

    @Column(nullable = false, unique = true, length = 50)
    private String number;

    @Column(name = "valid_from", nullable = false)
    private LocalDate validFrom;

    @Column(name = "valid_until", nullable = false)
    private LocalDate validUntil;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_type", nullable = false, length = 20)
    private PaymentType paymentType;

    @Column(name = "deferral_days", nullable = false)
    private int deferralDays;

    @Column(name = "credit_limit", nullable = false, precision = 12, scale = 2)
    private BigDecimal creditLimit;

    @Column(name = "manager_name", nullable = false)
    private String managerName;

    @Column(name = "manager_email", nullable = false)
    private String managerEmail;

    @Column(name = "manager_phone", nullable = false, length = 30)
    private String managerPhone;

    @Column(name = "manager_photo")
    private byte[] managerPhoto;

    @Column(name = "manager_photo_type", length = 20)
    private String managerPhotoType;

    @Column(nullable = false)
    private byte[] file;
}
