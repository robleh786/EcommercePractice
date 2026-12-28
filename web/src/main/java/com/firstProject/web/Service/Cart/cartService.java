package com.firstProject.web.Service.Cart;

import com.firstProject.web.Models.Cart;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Repository.CartRepository;
import com.firstProject.web.Response.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class cartService implements iCartService {

    private final CartRepository cartRepository;
    private static final Logger cartLogger = LoggerFactory.getLogger(cartService.class);

    public cartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart getOrAddCart(String id){
        try {
            Cart cart = cartRepository.findById(id).orElseGet(()->new Cart(id));
            cartLogger.info("the cart has been made"+cart);
            return cart;
        } catch (Exception e) {
            cartLogger.warn("cart could not be made"+ e.getMessage());
            throw new RuntimeException("failed to find or create cart"+e);
        }


    }

    public Cart addToCart (Product product, Cart cart){
        if((product==null) || ( cart==null)){
            cartLogger.warn("product or cart could not be found hence the fail");
            throw new ResourceNotFoundException("could not find cart or product");
        }
        List<Cart.CartItem> items = cart.getItems();
        Optional<Cart.CartItem> exists = items.stream().
                filter(item->item.getProductId().equals(product.getId())).findFirst();
        if(exists.isPresent()){
            cartLogger.info("Incremented quantity for product {} in cart {}", product.getId(), cart.getUserId());
            Cart.CartItem item = exists.get();
            item.setQuantity(item.getQuantity()+1);
        }
        else{
            items.add(new Cart.CartItem(product.getId(),1));
        }
        try {
            Cart saved = cartRepository.save(cart);
            cartLogger.debug("Cart {} saved successfully", cart.getUserId());
            return saved;
        } catch (Exception e) {
            cartLogger.error("Failed to save cart {} for product {}", cart.getUserId(), product.getId(), e);
            throw new RuntimeException("Failed to save cart", e);
        }
    }

}
