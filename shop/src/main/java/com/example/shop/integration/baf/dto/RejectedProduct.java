package com.example.shop.integration.baf.dto;

// Товар, который не приняли, и причина
public record RejectedProduct(
        String externalId,
        String reason
) {}
