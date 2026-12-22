package com.firstProject.web.requestObjects;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(collection = "addProductRequest")
public class AddProductRequest {
    @Id
    private String id;
    private Integer inventory;
    private String description;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public AddProductRequest(String id, Integer inventory, String description, String brand, BigDecimal price, Integer stock, String categoryName, String name) {
        this.id = id;
        this.inventory = inventory;
        this.description = description;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
        this.categoryName = categoryName;
        this.name = name;
    }

    private String brand;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getInventory() {
        return inventory;
    }

    public void setInventory(Integer inventory) {
        this.inventory = inventory;
    }

    public @Min(0) BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Min(0)
    private BigDecimal price;

    @Min(0)
    private Integer stock;

    @NotBlank(message = "category name is needed")
    private String categoryName;

    @Size(max = 100)
    @NotBlank(message = "name is mandetory")
    private String name;


}
