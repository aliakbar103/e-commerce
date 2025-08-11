package com.lts.ecommerce.productservice.dto;

import jakarta.validation.constraints.NotEmpty;

public class CategoryRequestDTO {

    @NotEmpty(message = "Category name is required")
    private String name;

    @NotEmpty(message = "Category Description Is Required")
    private String description;

    public CategoryRequestDTO() {
    }

    public CategoryRequestDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "CategoryRequestDTO{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
