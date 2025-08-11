package com.lts.ecommerce.productservice.mapper;

import com.lts.ecommerce.productservice.dto.CategoryRequestDTO;
import com.lts.ecommerce.productservice.dto.CategoryResponseDTO;
import com.lts.ecommerce.productservice.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequestDTO dto) {
        Category category = new Category();
        category.setName(dto.getName().toUpperCase());
        category.setDescription(dto.getDescription());
        return category;
    }

    public static CategoryResponseDTO toDTO(Category entity) {
        CategoryResponseDTO dto = new CategoryResponseDTO();
        dto.setCategoryId(entity.getCategoryId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());
        return dto;
    }
}
