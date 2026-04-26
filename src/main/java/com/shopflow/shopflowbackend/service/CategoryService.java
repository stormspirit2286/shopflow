package com.shopflow.shopflowbackend.service;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreationRequest category);
}
