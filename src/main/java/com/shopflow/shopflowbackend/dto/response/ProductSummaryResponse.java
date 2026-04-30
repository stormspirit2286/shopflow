package com.shopflow.shopflowbackend.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductSummaryResponse(
        UUID id,
        String name,
        String slug,
        String thumbnailUrl,
        BigDecimal price,
        BigDecimal originalPrice,
        BigDecimal averageRating,
        Integer reviewCount,
        Integer soldCount,
        Boolean isActive,
        CategoryInfo category
) {
    public record CategoryInfo(
            UUID id,
            String name,
            String slug
    ) {}
}
