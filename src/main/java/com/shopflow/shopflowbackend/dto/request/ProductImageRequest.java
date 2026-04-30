package com.shopflow.shopflowbackend.dto.request;

public record ProductImageRequest(
        String altText,
        Integer sortOrder
) {}
