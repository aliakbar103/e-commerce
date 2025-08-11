package com.lts.ecommerce.productservice.controller;

import com.lts.ecommerce.productservice.dto.CategoryRequestDTO;
import com.lts.ecommerce.productservice.dto.CategoryResponseDTO;
import com.lts.ecommerce.productservice.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String,Object>> create(@Valid @RequestBody CategoryRequestDTO dto) {
        var response  = new LinkedHashMap<String,Object>();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCT",categoryService.createCategory(dto));
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<Map<String,Object>> getAll() {
        var response  = new LinkedHashMap<String,Object>();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCTS",categoryService.getAllCategories());
        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Map<String,Object>> getById(@PathVariable Long id) {
        var response  = new LinkedHashMap<String,Object>();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCT",categoryService.getCategoryById(id));

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String,Object>> update(@PathVariable Long id, @Valid @RequestBody CategoryRequestDTO dto) {
        var response  = new LinkedHashMap<String,Object>();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCT",categoryService.updateCategory(id, dto));
        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,Object>> delete(@PathVariable Long id) {
        var response  = new LinkedHashMap<String,Object>();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        categoryService.deleteCategory(id);
        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }
}
