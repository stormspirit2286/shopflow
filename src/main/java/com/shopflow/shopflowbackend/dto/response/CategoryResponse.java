package com.shopflow.shopflowbackend.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record CategoryResponse(
        UUID id,
        String name,
        String slug,
        String description,
        String imageUrl,
        Integer sortOrder,
        Boolean isActive,
        LocalDateTime createdAt,
        ParentInfo parent,
        List<CategoryResponse> children
) {
    public record ParentInfo(
            UUID id,
            String name,
            String slug
    ) {}
}
