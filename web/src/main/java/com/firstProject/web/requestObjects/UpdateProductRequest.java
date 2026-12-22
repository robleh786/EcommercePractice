package com.firstProject.web.requestObjects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "UpdateProductRequest")
public class UpdateProductRequest {

    private String id;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    private String brand;

    public UpdateProductRequest(String id, String brand, BigDecimal price, Integer inventory, String description, String name, String categoryName) {
        this.id = id;
        this.brand = brand;
        this.price = price;
        this.inventory = inventory;
        this.description = description;
        this.name = name;
        this.categoryName = categoryName;
    }

    private BigDecimal price;
    private Integer inventory;
    private String description;
    @Size(max = 100)
    @NotBlank(message = "name is mandetory")
    private String name;
    @NotBlank(message = "category name is needed")
    private String categoryName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getInventory() {
        return inventory;
    }

    public void setInventory(Integer inventory) {
        this.inventory = inventory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public UpdateProductRequest(String id, BigDecimal price, Integer inventory, String description, String name, String categoryName) {
        this.id = id;
        this.price = price;
        this.inventory = inventory;
        this.description = description;
        this.name = name;
        this.categoryName = categoryName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
