package com.shopflow.shopflowbackend.service;

import com.shopflow.shopflowbackend.dto.request.ProductCreationRequest;
import com.shopflow.shopflowbackend.dto.request.ProductFilterRequest;
import com.shopflow.shopflowbackend.dto.request.ProductImageRequest;
import com.shopflow.shopflowbackend.dto.response.PageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductDetailsResponse;
import com.shopflow.shopflowbackend.dto.response.ProductImageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductSummaryResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

public interface ProductService {
    ProductDetailsResponse createProduct(ProductCreationRequest request);
    PageResponse<ProductSummaryResponse> getProducts(ProductFilterRequest filter, Pageable pageable);
    ProductDetailsResponse getProductById(UUID id);
    ProductDetailsResponse updateProduct(UUID id, ProductCreationRequest request);
    void deleteProduct(UUID id);
    ProductImageResponse addImageToProduct(UUID id, MultipartFile file, ProductImageRequest request);
    void deleteProductImage(UUID productId, UUID imageId);
}
