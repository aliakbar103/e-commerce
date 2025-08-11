package com.lts.ecommerce.productservice.service.impl;

import com.lts.ecommerce.productservice.dto.ProductRequestDTO;
import com.lts.ecommerce.productservice.dto.ProductResponseDTO;
import com.lts.ecommerce.productservice.entity.Category;
import com.lts.ecommerce.productservice.entity.Inventory;
import com.lts.ecommerce.productservice.entity.Product;
import com.lts.ecommerce.productservice.exceptions.DuplicateElementException;
import com.lts.ecommerce.productservice.exceptions.ElementNotFoundException;
import com.lts.ecommerce.productservice.mapper.ProductMapper;
import com.lts.ecommerce.productservice.repository.CategoryRepository;
import com.lts.ecommerce.productservice.repository.ProductRepository;
import com.lts.ecommerce.productservice.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CategoryRepository categoryRepository;

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        var products = productRepository.findAll();
        List<ProductResponseDTO> productResponseDTOS  = products.stream().map(ProductMapper::toProductResponseDTO).toList();
        return productResponseDTOS;
    }

    @Override
    public ProductResponseDTO getProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(()->  new ElementNotFoundException("Product With Id "+id+"Not Found"));

        return ProductMapper.toProductResponseDTO(product);

    }

    @Override
    @Transactional
    public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO) {

        if (productRepository.existByName(productRequestDTO.getName().toUpperCase()))
            throw new DuplicateElementException("Product Already Exist With Name :"+productRequestDTO.getName());

        Category category = categoryRepository.findById(productRequestDTO.getCategoryId()).orElseThrow(()->new ElementNotFoundException("Category Not Found For Category Id : "+productRequestDTO.getCategoryId()));
        Inventory inventory = new Inventory();
        inventory.setActivePrice(true);
        inventory.setUnitPrice(productRequestDTO.getPrice());
        inventory.setQuantity(productRequestDTO.getQuantity());
        inventory.setLastUpdate(LocalDateTime.now());
        inventory.setStockDate(LocalDateTime.now());
        Product product = new Product();
        product.setName(productRequestDTO.getName().toUpperCase());
        product.setDescription(productRequestDTO.getDescription());
        product.setCategoty(category);
        product.setInventory(inventory);
        return ProductMapper.toProductResponseDTO(productRepository.save(product));
    };
}
