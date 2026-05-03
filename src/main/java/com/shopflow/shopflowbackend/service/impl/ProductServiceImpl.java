package com.shopflow.shopflowbackend.service.impl;

import com.shopflow.shopflowbackend.dto.request.ProductCreationRequest;
import com.shopflow.shopflowbackend.dto.request.ProductFilterRequest;
import com.shopflow.shopflowbackend.dto.request.ProductImageRequest;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductDetailsResponse;
import com.shopflow.shopflowbackend.dto.response.ProductImageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductSummaryResponse;
import com.shopflow.shopflowbackend.entity.Category;
import com.shopflow.shopflowbackend.entity.Product;
import com.shopflow.shopflowbackend.exception.AppException;
import com.shopflow.shopflowbackend.exception.ErrorCode;
import com.shopflow.shopflowbackend.mapper.ProductMapper;
import com.shopflow.shopflowbackend.repository.CategoryRepository;
import com.shopflow.shopflowbackend.repository.ProductRepository;
import com.shopflow.shopflowbackend.repository.spec.ProductSpecification;
import com.shopflow.shopflowbackend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductDetailsResponse createProduct(ProductCreationRequest request) {
        if (productRepository.existsBySlug(request.slug())) {
            throw new AppException(ErrorCode.PRODUCT_SLUG_EXISTED);
        }

        if (productRepository.existsByName(request.name())) {
            throw new AppException(ErrorCode.PRODUCT_NAME_EXISTED);
        }
        Category category = categoryRepository.findById(request.categoryId()).orElseThrow(
                () -> new AppException(ErrorCode.CATEGORY_NOT_EXISTED)
        );

        Product product = productMapper.toEntity(request);
        product.setCategory(category);
        return productMapper.toDetailsResponse(productRepository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductSummaryResponse> getProducts(ProductFilterRequest filter, Pageable pageable) {
        Specification<Product> spec = Specification
                .where(ProductSpecification.hasName(filter.keyword()))
                .and(ProductSpecification.hasPriceBetween(filter.minPrice(), filter.maxPrice()))
                .and(ProductSpecification.hasCategoryId(filter.categoryId()))
                .and(ProductSpecification.hasIsActive(true));
        Page<ProductSummaryResponse> page = productRepository.findAll(spec, pageable)
                .map(productMapper::toSummaryResponse);
        return PageResponse.of(page);
    }

    @Override
    public ProductDetailsResponse getProductById(UUID id) {
        return null;
    }

    @Override
    public ProductDetailsResponse updateProduct(UUID id, ProductCreationRequest request) {
        return null;
    }

    @Override
    public void deleteProduct(UUID id) {

    }

    @Override
    public ProductImageResponse addImageToProduct(UUID id, MultipartFile file, ProductImageRequest request) {
        return null;
    }

    @Override
    public void deleteProductImage(UUID productId, UUID imageId) {

    }
}
