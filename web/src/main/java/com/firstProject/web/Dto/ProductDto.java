package com.firstProject.web.Dto;

import java.math.BigDecimal;
import java.util.List;

public class ProductDto {
    private String id;
    private String name;
    private String description;
    private BigDecimal price;

    public ProductDto(String id, String name, String description, BigDecimal price, int stock, String categoryName, List<ImageDto> images) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.categoryName = categoryName;
        this.images = images;
    }

    private int stock;
    private String categoryName;
    private List<ImageDto> images;

    public ProductDto() {

    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public List<ImageDto> getImages() { return images; }
    public void setImages(List<ImageDto> images) { this.images = images; }
}