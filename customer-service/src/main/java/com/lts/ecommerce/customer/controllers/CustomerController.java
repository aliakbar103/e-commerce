package com.lts.ecommerce.customer.controllers;

import com.lts.ecommerce.customer.dto.CustomerDTO;
import com.lts.ecommerce.customer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllCustomers(){
        List<CustomerDTO> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    @PostMapping("/add")
    public CustomerDTO addCustomer(@RequestBody @Valid CustomerDTO customerDTO){
        return customerService.createCustomer(customerDTO);
    }
}
