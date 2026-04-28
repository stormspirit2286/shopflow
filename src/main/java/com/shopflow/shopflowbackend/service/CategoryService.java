package com.shopflow.shopflowbackend.service;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryFlatResponse;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreationRequest category);

    PageResponse<CategoryFlatResponse> findAllByPage(String name, Pageable pageable);

    CategoryResponse updateCategory(UUID categoryId, CategoryCreationRequest category);

    CategoryResponse getById(UUID categoryId);

    void  deleteCategory(UUID categoryId);

    List<CategoryResponse> getTree();
}
