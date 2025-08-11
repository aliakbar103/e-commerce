package com.lts.ecommerce.customer.repositories;

import com.lts.ecommerce.customer.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
