package com.shopflow.shopflowbackend.controller;

import com.shopflow.shopflowbackend.dto.request.ProductCreationRequest;
import com.shopflow.shopflowbackend.dto.request.ProductFilterRequest;
import com.shopflow.shopflowbackend.dto.response.ApiResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductDetailsResponse;
import com.shopflow.shopflowbackend.dto.response.ProductSummaryResponse;
import com.shopflow.shopflowbackend.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("createdAt", "price", "name", "soldCount", "averageRating");

    private final ProductService productService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductDetailsResponse>> createProduct(
            @Valid @RequestBody ProductCreationRequest request) {
        ProductDetailsResponse data = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(data, "Product created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ProductSummaryResponse>>> getProducts(
            @RequestParam(value = "pageSize", defaultValue = "10") int pageSize,
            @RequestParam(value = "pageIndex", defaultValue = "0") int pageIndex,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "categoryId", required = false) UUID categoryId,
            @RequestParam(value = "minPrice", required = false) BigDecimal minPrice,
            @RequestParam(value = "maxPrice", required = false) BigDecimal maxPrice,
            @RequestParam(value = "sort", defaultValue = "createdAt:desc") List<String> sort
            ) {
        List<Sort.Order> orders = new ArrayList<>();
        for (String s : sort) {
            String[] parts = s.split(":");
            String field = parts[0].trim();
            if (!ALLOWED_SORT_FIELDS.contains(field)) continue;
            Sort.Direction direction = parts.length > 1 && parts[1].trim().equalsIgnoreCase("desc")
                    ? Sort.Direction.DESC
                    : Sort.Direction.ASC;
            orders.add(new Sort.Order(direction, field));
        }
        if (orders.isEmpty()) {
            orders.add(Sort.Order.desc("createdAt"));
        }

        ProductFilterRequest filter = new ProductFilterRequest(
                keyword,
                categoryId,
                maxPrice,
                minPrice
        );
        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by(orders));
        PageResponse<ProductSummaryResponse> data = productService.getProducts(filter, pageable);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(data, "Get products successfully"));
    }
}
