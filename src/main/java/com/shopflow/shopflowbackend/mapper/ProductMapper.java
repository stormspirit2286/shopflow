package com.shopflow.shopflowbackend.mapper;

import com.shopflow.shopflowbackend.dto.request.ProductCreationRequest;
import com.shopflow.shopflowbackend.dto.response.ProductDetailsResponse;
import com.shopflow.shopflowbackend.dto.response.ProductImageResponse;
import com.shopflow.shopflowbackend.dto.response.ProductSummaryResponse;
import com.shopflow.shopflowbackend.entity.Category;
import com.shopflow.shopflowbackend.entity.Product;
import com.shopflow.shopflowbackend.entity.ProductImage;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id",            ignore = true)
    @Mapping(target = "category",      ignore = true)
    @Mapping(target = "isActive",      ignore = true)
    @Mapping(target = "version",       ignore = true)
    @Mapping(target = "averageRating", ignore = true)
    @Mapping(target = "reviewCount",   ignore = true)
    @Mapping(target = "soldCount",     ignore = true)
    @Mapping(target = "images",        ignore = true)
    @Mapping(target = "cartItems",     ignore = true)
    @Mapping(target = "orderItems",    ignore = true)
    @Mapping(target = "reviews",       ignore = true)
    @Mapping(target = "createdAt",     ignore = true)
    @Mapping(target = "updatedAt",     ignore = true)
    Product toEntity(ProductCreationRequest request);

    @Mapping(target = "category", source = "category")
    @Mapping(target = "images",   source = "images")
    ProductDetailsResponse toDetailsResponse(Product product);

    @Mapping(target = "category", source = "category")
    ProductSummaryResponse toSummaryResponse(Product product);

    @Mapping(target = "id",   source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "slug", source = "slug")
    ProductDetailsResponse.CategoryInfo toCategoryInfo(Category category);

    @Mapping(target = "id",   source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "slug", source = "slug")
    ProductSummaryResponse.CategoryInfo toSummaryCategoryInfo(Category category);

    ProductImageResponse toImageResponse(ProductImage productImage);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id",            ignore = true)
    @Mapping(target = "category",      ignore = true)
    @Mapping(target = "isActive",      ignore = true)
    @Mapping(target = "version",       ignore = true)
    @Mapping(target = "averageRating", ignore = true)
    @Mapping(target = "reviewCount",   ignore = true)
    @Mapping(target = "soldCount",     ignore = true)
    @Mapping(target = "images",        ignore = true)
    @Mapping(target = "cartItems",     ignore = true)
    @Mapping(target = "orderItems",    ignore = true)
    @Mapping(target = "reviews",       ignore = true)
    @Mapping(target = "createdAt",     ignore = true)
    @Mapping(target = "updatedAt",     ignore = true)
    void updateEntity(ProductCreationRequest request, @MappingTarget Product product);
}
