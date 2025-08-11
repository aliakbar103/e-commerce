package com.lts.ecommerce.productservice.mapper;

import com.lts.ecommerce.productservice.dto.ProductResponseDTO;
import com.lts.ecommerce.productservice.entity.Inventory;
import com.lts.ecommerce.productservice.entity.Product;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

public class ProductMapper {
    public static ProductResponseDTO toProductResponseDTO(Product product){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setName(product.getName());
        productResponseDTO.setId(product.getId());

        productResponseDTO.setDescription(product.getDescription());
        BigDecimal activePrice = null;
        int totalQuantity = 0;
        for (Inventory inventory : product.getInventoryList()) {
            totalQuantity += inventory.getQuantity();

            if (activePrice == null && inventory.getActivePrice()) {
                activePrice = inventory.getUnitPrice();
            }
        }
        productResponseDTO.setAvailableQuantity(totalQuantity);
        productResponseDTO.setPrice(activePrice); // could be null
        productResponseDTO.setCategoryName(product.getCategoty().getName());

        return productResponseDTO;
    }
}
