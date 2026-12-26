package com.example.shop.integration.baf.dto;

import java.util.List;

public record ProductBatchResponse(
        int received,
        int accepted,
        List<RejectedProduct> rejected
) {}
