package com.firstProject.web.Models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "Cart")
public class Cart {
    @Id
    private String userId;
    private List<CartItem> items = new ArrayList<>();


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Cart(String userId, List<CartItem> items) {
        this.userId = userId;
        this.items = items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }


    public class CartItem {
        private String productId;
        private int quantity;
    }
}
