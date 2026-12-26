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

    public Cart(String userId) {
        this.userId = userId;
        this.items = items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }


    public static class CartItem {

        public CartItem(String id, int i) {
        }

        public String getProductId() {
            return productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        private String productId;
        private int quantity;
    }
}
