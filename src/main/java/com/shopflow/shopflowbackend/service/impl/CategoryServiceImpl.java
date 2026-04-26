package com.shopflow.shopflowbackend.service.impl;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.entity.Category;
import com.shopflow.shopflowbackend.exception.AppException;
import com.shopflow.shopflowbackend.exception.ErrorCode;
import com.shopflow.shopflowbackend.mapper.CategoryMapper;
import com.shopflow.shopflowbackend.repository.CategoryRepository;
import com.shopflow.shopflowbackend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;


    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryCreationRequest categoryRequest) {
        if (categoryRepository.existsBySlug(categoryRequest.slug())) {
            throw new AppException(ErrorCode.CATEGORY_SLUG_EXISTED);
        }

        if (categoryRepository.existsByName(categoryRequest.name())) {
            throw new AppException(ErrorCode.CATEGORY_NAME_EXISTED);
        }

        Category category = categoryMapper.toEntity(categoryRequest);

        Optional.ofNullable(categoryRequest.parentID()).ifPresent(id -> {
            Category parent = categoryRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
            category.setParent(parent);
        });
        return  categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    public PageResponse<CategoryResponse> findAllByPage(Pageable pageAble) {
        Page<Category> page = categoryRepository.findAll(pageAble);
        List<CategoryResponse> response = page.getContent().stream().map(categoryMapper::toResponse).toList();
        return PageResponse.<CategoryResponse>builder()
                .content(response)
                .pageNumber(page.getNumber())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .totalElements(page.getTotalElements())
                .pageSize(page.getSize())
                .build();
    }
}
