package com.lts.ecommerce.productservice.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PRODUCTS")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "PRODUCT_NAME",unique = true)
    private String name;

    @Column(name = "DESCRIPTION")
    private String description;


    @ManyToOne
    @JoinColumn(name = "CATEGORY_ID")
    private Category categoty;

    @OneToMany(mappedBy = "product",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @Where(clause = "IS_ACTIVE = true")
    private List<Inventory> inventoryList;

    public Product() {
    }

    public Product(Long id, String name, String description, Category categoty, List<Inventory> inventoryList) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.categoty = categoty;
        this.inventoryList = inventoryList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Category getCategoty() {
        return categoty;
    }

    public void setCategoty(Category categoty) {
        this.categoty = categoty;
    }

    public List<Inventory> getInventoryList() {
        return inventoryList;
    }

    public void setInventoryList(List<Inventory> inventoryList) {
        this.inventoryList = inventoryList;
    }

    public void setInventory(Inventory inventory){
        if (this.inventoryList == null)
            inventoryList = new ArrayList<>();

        inventory.setProduct(this);
        inventoryList.add(inventory);
    }
}
