package com.lts.ecommerce.customer.entities;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

import javax.print.attribute.standard.MediaSize;

@Entity
@Table(name = "CUSTOMER_ADDRESS")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ADDRESS_ID")
    private Long addressId;
    @Column(name = "STREET")
    private String street;
    @Column(name = "STATE")
    private String state;
    @Column(name = "COUNTRY")
    private String country;
    @Column(name = "CITY")
    private String city;
    @Column(name = "ZIP_CODE")
    private Integer zipCode;

    public Address() {
    }

    public Address(Long addressId, String street, String state, String country, String city, Integer zipCode) {
        this.addressId = addressId;
        this.street = street;
        this.state = state;
        this.country = country;
        this.city = city;
        this.zipCode = zipCode;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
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
}