package com.shopflow.shopflowbackend.controller;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.ApiResponse;
import com.shopflow.shopflowbackend.dto.response.CategoryFlatResponse;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(
            @Valid @RequestBody CategoryCreationRequest request) {
        CategoryResponse data = categoryService.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(data, "Category created successfully"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CategoryFlatResponse>>> getAllCategory(
            @RequestParam(defaultValue = "0")  int pageIndex,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false)    String name
    ) {
        Pageable pageable = PageRequest.of(pageIndex, pageSize, Sort.by("sortOrder").ascending());
        PageResponse<CategoryFlatResponse> response = categoryService.findAllByPage(name, pageable);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(response, "Get category successfully"));
    }

    @GetMapping("/tree")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getCategoryTree() {
        return ResponseEntity.ok(ApiResponse.success(categoryService.getTree(), "Get category tree successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.success(categoryService.getById(id), "Get category successfully"));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(
            @PathVariable UUID id,
            @Valid @RequestBody CategoryCreationRequest request) {
        return ResponseEntity.ok(ApiResponse.success(categoryService.updateCategory(id, request), "Category updated successfully"));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable UUID id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Category deleted successfully"));
    }
}
