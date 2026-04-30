package com.shopflow.shopflowbackend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ProductDetailsResponse(
        UUID id,
        String name,
        String slug,
        String description,
        String thumbnailUrl,
        BigDecimal price,
        BigDecimal originalPrice,
        Integer stockQuantity,
        BigDecimal averageRating,
        Integer reviewCount,
        Integer soldCount,
        Boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        CategoryInfo category,
        List<ProductImageResponse> images
) {
    public record CategoryInfo(
            UUID id,
            String name,
            String slug
    ) {}
}
