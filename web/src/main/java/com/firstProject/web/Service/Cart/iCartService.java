package com.firstProject.web.Service.Cart;

import com.firstProject.web.Models.Cart;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Repository.CartRepository;

public interface iCartService {
    Cart getOrAddCart(String id);
    Cart addToCart (Product product,Cart cart);
}