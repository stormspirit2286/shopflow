package com.shopflow.shopflowbackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CategoryCreationRequest(
        @NotBlank(message = "NAME_CATEGORY_INVALID")
        @Size(min = 3, max = 100, message = "NAME_SIZE_CATEGORY_INVALID")
        String name,
        @NotBlank(message = "SLUG_CATEGORY_INVALID")
        String slug,
        String description,
        String imageUrl,
        Integer sortOrder,
        UUID parentID
) {
}
