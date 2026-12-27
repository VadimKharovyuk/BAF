package com.example.shop.integration.baf.dto;

import java.util.List;

// Ответ для BAF: сколько товаров пришло, сколько принято и какие отклонены
public record ProductBatchResponse(
        int received,
        int accepted,
        List<RejectedProduct> rejected
) {}
