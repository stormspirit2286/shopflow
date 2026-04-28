package com.shopflow.shopflowbackend.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CategoryFlatResponse (
        UUID id,
        String name,
        String slug,
        String description,
        String imageUrl,
        Integer sortOrder,
        Boolean isActive,
        LocalDateTime createdAt,
        CategoryResponse.ParentInfo parent
) {
    public record ParentInfo(
            UUID id,
            String name,
            String slug
    ) {}
}
