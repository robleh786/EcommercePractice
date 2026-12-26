package com.firstProject.web.Service.Cart;

import com.firstProject.web.Models.Cart;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Repository.CartRepository;
import com.firstProject.web.Response.ApiResponse;
import org.springframework.http.ResponseEntity;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public class cartService {

    private final CartRepository cartRepository;


    public cartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart getOrAddCart(String id){
        Cart cart = cartRepository.findById(id).orElseGet(()->new Cart(id));
        return cart;


    }

    public void addToCart (Product product,Cart cart){
        List<Cart.CartItem> items = cart.getItems();
       Optional<Cart.CartItem> exists = items.stream().
                filter(item->item.getProductId().equals(product.getId())).findFirst();
        if(exists.isPresent()){
            Cart.CartItem item = exists.get();
            item.setQuantity(item.getQuantity()+1);
        }
        else{
            items.add(new Cart.CartItem(product.getId(),1));
        }
        cartRepository.save(cart);
    }

}
