package com.example.fakebaf.exchange;

import java.util.List;

// Ответ магазина на пачку товаров
public record ProductBatchResultDto(int received, int accepted, List<Rejected> rejected) {

    // Товар, который магазин не принял, и причина
    public record Rejected(String externalId, String reason) {
    }
}
