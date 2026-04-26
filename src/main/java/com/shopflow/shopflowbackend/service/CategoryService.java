package com.shopflow.shopflowbackend.service;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreationRequest category);

    PageResponse<CategoryResponse> findAllByPage(Pageable pageable);
}
