package com.shopflow.shopflowbackend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
        CategoryInfo category,
        LocalDateTime createdAt
) {
    public record CategoryInfo(
            UUID id,
            String name,
            String slug
    ) {}
}
