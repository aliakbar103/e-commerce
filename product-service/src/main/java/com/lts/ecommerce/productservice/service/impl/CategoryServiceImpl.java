package com.lts.ecommerce.productservice.service.impl;

import com.lts.ecommerce.productservice.dto.CategoryRequestDTO;
import com.lts.ecommerce.productservice.dto.CategoryResponseDTO;
import com.lts.ecommerce.productservice.entity.Category;
import com.lts.ecommerce.productservice.exceptions.DuplicateElementException;
import com.lts.ecommerce.productservice.exceptions.ElementNotFoundException;
import com.lts.ecommerce.productservice.mapper.CategoryMapper;
import com.lts.ecommerce.productservice.repository.CategoryRepository;
import com.lts.ecommerce.productservice.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO dto) {
        if (categoryRepository.existsByName(dto.getName().toUpperCase()))
            throw new DuplicateElementException("Category Already Exist With Name : "+dto.getName());;
        Category category = CategoryMapper.toEntity(dto);
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDTO getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Category not found with ID: " + id));
        return CategoryMapper.toDTO(category);
    }

    @Override
    public CategoryResponseDTO updateCategory(Long id, CategoryRequestDTO dto) {
        Category existing = categoryRepository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException("Category not found with ID: " + id));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        return CategoryMapper.toDTO(categoryRepository.save(existing));
    }

    @Override
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ElementNotFoundException("Category not found with ID: " + id);
        }
        categoryRepository.deleteById(id);
    }
}
