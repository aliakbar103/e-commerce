package com.lts.ecommerce.customer.mapper;

import com.lts.ecommerce.customer.dto.CustomerDTO;
import com.lts.ecommerce.customer.entities.Address;
import com.lts.ecommerce.customer.entities.Customer;
import org.springframework.stereotype.Service;

public class CustomerMapper {

    public static Customer toEntity(CustomerDTO customerDTO) {

        if (customerDTO != null)
            return new Customer(customerDTO.getId(),customerDTO.getFirstName(),customerDTO.getLastName(), customerDTO.getEmail(), customerDTO.getPhone(), AddressMapper.toEntity(customerDTO.getAddressDTO()));

        return null;
    }

    public static CustomerDTO toDTO(Customer customer){
        if (customer!=null)
            return new CustomerDTO(customer.getCustomerId(), customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getPhone(), AddressMapper.toDTO(customer.getAddress()));
        return null;
    }
}
