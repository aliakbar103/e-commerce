package com.lts.ecommerce.productservice.repository;

import com.lts.ecommerce.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    boolean existByName(String name); // for uniqueness
}
