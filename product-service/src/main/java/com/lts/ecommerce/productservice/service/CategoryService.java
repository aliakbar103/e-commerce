package com.lts.ecommerce.productservice.service;

import com.lts.ecommerce.productservice.dto.CategoryResponseDTO;
import com.lts.ecommerce.productservice.dto.CategoryRequestDTO;
import java.util.List;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryRequestDTO dto);
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(Long id);
    CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto);
    void deleteCategory(Long id);
}
