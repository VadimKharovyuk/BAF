package com.example.shop.integration.baf.log;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

// Запись журнала: что прислал BAF и чем это закончилось. После создания не меняется
@Entity
@Table(name = "integration_log")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // нужен только Hibernate
public class IntegrationLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String endpoint;

    @Column(nullable = false)
    private int received;

    @Column(nullable = false)
    private int accepted;

    @Column(nullable = false)
    private int rejected;

    // причины отказов, null если отказов не было
    @Column(name = "error_text", columnDefinition = "text")
    private String errorText;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // Новая запись. id и время заполняются сами при сохранении
    public IntegrationLog(String endpoint, int received, int accepted, int rejected, String errorText) {
        this.endpoint = endpoint;
        this.received = received;
        this.accepted = accepted;
        this.rejected = rejected;
        this.errorText = errorText;
    }
}
