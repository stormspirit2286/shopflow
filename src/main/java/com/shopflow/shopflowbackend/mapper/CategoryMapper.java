package com.shopflow.shopflowbackend.mapper;

import com.shopflow.shopflowbackend.dto.request.CategoryCreationRequest;
import com.shopflow.shopflowbackend.dto.response.CategoryFlatResponse;
import com.shopflow.shopflowbackend.dto.response.CategoryResponse;
import com.shopflow.shopflowbackend.entity.Category;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    @Mapping(target = "id",        ignore = true)
    @Mapping(target = "parent",    ignore = true)
    @Mapping(target = "children",  ignore = true)
    @Mapping(target = "products",  ignore = true)
    @Mapping(target = "isActive",  constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "sortOrder", source = "sortOrder")
    Category toEntity(CategoryCreationRequest request);

    @Mapping(target = "parent",   source = "parent")
    @Mapping(target = "children", source = "children")
    CategoryResponse toResponse(Category category);

    @Mapping(target = "id",   source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "slug", source = "slug")
    CategoryResponse.ParentInfo toParentInfo(Category category);

    @Mapping(target = "parent",   source = "parent")
    CategoryFlatResponse toFlatResponse(Category category);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(CategoryCreationRequest request, @MappingTarget Category category);
}

