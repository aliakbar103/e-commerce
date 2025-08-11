package com.lts.ecommerce.productservice.controller;

import com.lts.ecommerce.productservice.dto.ProductRequestDTO;
import com.lts.ecommerce.productservice.dto.ProductResponseDTO;
import com.lts.ecommerce.productservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<Map<String,Object>> addProduct(@RequestBody @Valid ProductRequestDTO productRequestDTO){
        var response = new LinkedHashMap<String,Object>();
        var productResponse = productService.addProduct(productRequestDTO);
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCT",productResponse);

        return new ResponseEntity<>(response,HttpStatus.OK);


    }

    @GetMapping("/get")
    public ResponseEntity<Map<String,Object>> getAllProducts(){
        var response = new LinkedHashMap<String,Object>();
        List<ProductResponseDTO> products= productService.getAllProducts();
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCTS",products);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Map<String,Object>> getProductsById(@PathVariable Long id){
        var response = new LinkedHashMap<String,Object>();
        ProductResponseDTO product= productService.getProductById(id);
        response.put("SUCCESS",true);
        response.put("ERROR",false);
        response.put("PRODUCT",product);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}
