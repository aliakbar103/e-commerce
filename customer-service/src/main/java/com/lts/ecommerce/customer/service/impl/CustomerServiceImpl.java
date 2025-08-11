package com.lts.ecommerce.customer.service.impl;

import com.lts.ecommerce.customer.dto.CustomerDTO;
import com.lts.ecommerce.customer.mapper.CustomerMapper;
import com.lts.ecommerce.customer.repositories.CustomerRepository;
import com.lts.ecommerce.customer.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;

    }



    @Override
    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        return CustomerMapper.toDTO(customerRepository.save(CustomerMapper.toEntity(customerDTO)));
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }
}
