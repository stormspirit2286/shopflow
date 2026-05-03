package com.shopflow.shopflowbackend.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductFilterRequest (
    String keyword,
    UUID categoryId,
    BigDecimal maxPrice,
    BigDecimal minPrice
) {
    public ProductFilterRequest () {
        this("", null, null, null);
    }
}
