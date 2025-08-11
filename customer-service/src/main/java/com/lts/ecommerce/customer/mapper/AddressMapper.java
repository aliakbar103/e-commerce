package com.lts.ecommerce.customer.mapper;

import com.lts.ecommerce.customer.dto.AddressDTO;
import com.lts.ecommerce.customer.entities.Address;

public class AddressMapper {
    public static Address toEntity(AddressDTO addressDTO){

        if (addressDTO !=null){
            return new Address(addressDTO.getId(), addressDTO.getStreet(), addressDTO.getState(), addressDTO.getCountry(), addressDTO.getCity(), addressDTO.getZipCode());
        }

        return null;
    }

    public static AddressDTO toDTO(Address address) {
        if (address!=null)
            return new AddressDTO(address.getAddressId(), address.getStreet(), address.getCity(), address.getState(), address.getCountry(),address.getZipCode());
        return null;
    }
}
