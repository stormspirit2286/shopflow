package com.shopflow.shopflowbackend.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record ProductImageResponse(
        UUID id,
        String url,
        String altText,
        Integer sortOrder,
        Boolean isMain,
        LocalDateTime createdAt
) {}
