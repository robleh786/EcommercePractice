package com.firstProject.web.Controller;

import com.firstProject.web.Dto.UserDto;
import com.firstProject.web.Models.Cart;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Response.ApiResponse;
import com.firstProject.web.Service.Cart.cartService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cart")
public class cartController {
    final private cartService cartService;
    final private Logger log = LoggerFactory.getLogger(cartController.class);

    public cartController(cartService cartService, SecurityContextRepository securityContextRepository) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addingToCart(@RequestBody Product product) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        UserDto userDto = (UserDto) authentication.getPrincipal();
        String userId = userDto.getId();

        try {
            Cart userCart = cartService.getOrAddCart(userId);
            Cart updated = cartService.addToCart(product, userCart);
            return ResponseEntity.ok(new ApiResponse("Added to cart", updated));
        } catch (IllegalArgumentException e) {
            log.warn("Invalid add-to-cart request: {}", e.getMessage());
            return ResponseEntity.badRequest().body(new ApiResponse(e.getMessage(), null));
        } catch (Exception e) {
            log.error("Unexpected error adding to cart", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Could not add to cart", null));
        }
    }
}
