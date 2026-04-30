package com.shopflow.shopflowbackend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductCreationRequest(

        @NotBlank(message = "PRODUCT_NAME_INVALID")
        @Size(min = 3, max = 255, message = "PRODUCT_NAME_SIZE_INVALID")
        String name,

        @NotBlank(message = "PRODUCT_SLUG_INVALID")
        String slug,

        String description,

        @NotNull(message = "PRODUCT_PRICE_INVALID")
        @DecimalMin(value = "0.01", message = "PRODUCT_PRICE_INVALID")
        BigDecimal price,

        BigDecimal originalPrice,

        @NotNull
        @Min(value = 0, message = "PRODUCT_STOCK_INVALID")
        Integer stockQuantity,

        String thumbnailUrl,

        @NotNull(message = "PRODUCT_CATEGORY_INVALID")
        UUID categoryId,

        Boolean isActive
) {}
