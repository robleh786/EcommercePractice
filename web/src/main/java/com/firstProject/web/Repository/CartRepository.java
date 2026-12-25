package com.firstProject.web.Repository;

import com.firstProject.web.Models.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CartRepository extends MongoRepository<Cart, String> {
}
