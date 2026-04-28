package com.shopflow.shopflowbackend.service.impl;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryFlatResponse;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.entity.Category;
import com.shopflow.shopflowbackend.exception.AppException;
import com.shopflow.shopflowbackend.exception.ErrorCode;
import com.shopflow.shopflowbackend.mapper.CategoryMapper;
import com.shopflow.shopflowbackend.repository.CategoryRepository;
import com.shopflow.shopflowbackend.service.CategoryService;
import com.shopflow.shopflowbackend.repository.spec.CategorySpec;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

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
    @Transactional(readOnly = true)
    public PageResponse<CategoryFlatResponse> findAllByPage(String name, Pageable pageable) {
        return PageResponse.of(
                categoryRepository.findAll(CategorySpec.hasName(name), pageable)
                        .map(categoryMapper::toFlatResponse)
        );
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(UUID categoryId, CategoryCreationRequest categoryUpdate) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));

        if (!category.getSlug().equals(categoryUpdate.slug())) {
            if (categoryRepository.existsBySlug(categoryUpdate.slug())) {
                throw new AppException(ErrorCode.CATEGORY_SLUG_EXISTED);
            }
        }

        if (!category.getName().equals(categoryUpdate.name())) {
            if (categoryRepository.existsByName(categoryUpdate.name())) {
                throw new AppException(ErrorCode.CATEGORY_NAME_EXISTED);
            }
        }

        if (categoryUpdate.parentID() != null) {
            if (Objects.equals(categoryUpdate.parentID(), categoryId)) {
                throw new AppException(ErrorCode.CATEGORY_PARENT_INVALID);
            }
            Category parent = categoryRepository.findById(categoryUpdate.parentID())
                    .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
            category.setParent(parent);
        } else {
            category.setParent(null);
        }

        categoryMapper.updateEntity(categoryUpdate, category);

        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getById(UUID categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));
        return categoryMapper.toResponse(category);
    }

    @Override
    @Transactional
    public void deleteCategory(UUID categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED));

        boolean hasActiveChild = category.getChildren().stream().anyMatch(child -> Boolean.TRUE.equals(child.getIsActive()));
        if (hasActiveChild) {
            throw new AppException(ErrorCode.CATEGORY_HAS_CHILDREN);
        }
        category.setIsActive(false);
        categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getTree() {
        return categoryRepository.findAllByParentIsNull()
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }
}
