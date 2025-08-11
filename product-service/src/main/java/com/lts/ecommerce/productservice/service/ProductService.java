package com.lts.ecommerce.productservice.service;

import com.lts.ecommerce.productservice.dto.ProductRequestDTO;
import com.lts.ecommerce.productservice.dto.ProductResponseDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface ProductService {
    public List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO getProductById(Long id);

    ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO);
}
