package com.lts.ecommerce.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public class CustomerDTO {

    private Long id;
    @NotNull(message = "First Name Should Not be Null")
    private String firstName;

    @NotNull(message = "Last Name Should Not be Null")
    private String lastName;

    @NotNull(message = "Email Should Not be Null")
    @Email(message = "Email is Not Valid")
    private String email;

    @NotNull(message = "Phone Number Should Not be Null")
    private String phone;

    @NotNull(message = "Please Enter a Valid Address")
    private AddressDTO addressDTO;

    public CustomerDTO() {
    }

    public CustomerDTO(Long id, String firstName, String lastName, String email, String phone, AddressDTO addressDTO) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.addressDTO = addressDTO;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public AddressDTO getAddressDTO() {
        return addressDTO;
    }

    public void setAddressDTO(AddressDTO addressDTO) {
        this.addressDTO = addressDTO;
    }

    @Override
    public String toString() {
        return "CustomerDTO{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", addressDTO=" + addressDTO +
                '}';
    }
}
