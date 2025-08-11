package com.lts.ecommerce.customer.dto;

import jakarta.validation.constraints.NotNull;

public class AddressDTO {
    private Long id;

    @NotNull(message = "Street Should Not be Null")
    private String street;

    @NotNull(message = "City Should Not be Null")
    private String city;

    @NotNull(message = "State Should Not be Null")
    private String state;

    @NotNull(message = "Country Should Not be Null")
    private String country;


    @NotNull(message = "Zip Should Not be Null")
    private Integer zipCode;

    public AddressDTO() {
    }

    public AddressDTO(Long id, String street, String city, String state, String country, Integer zipCode) {
        this.id = id;
        this.street = street;
        this.city = city;
        this.state = state;
        this.country = country;
        this.zipCode = zipCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Integer getZipCode() {
        return zipCode;
    }

    public void setZipCode(Integer zipCode) {
        this.zipCode = zipCode;
    }

    @Override
    public String toString() {
        return "AddressDTO{" +
                "id=" + id +
                ", street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                ", zipCode=" + zipCode +
                '}';
    }
}
