package com.lts.ecommerce.customer.service;

import com.lts.ecommerce.customer.dto.CustomerDTO;
import com.lts.ecommerce.customer.entities.Customer;

import java.util.List;

public interface CustomerService {

    CustomerDTO createCustomer(CustomerDTO customerDTO);

    List<CustomerDTO> getAllCustomers();
}
