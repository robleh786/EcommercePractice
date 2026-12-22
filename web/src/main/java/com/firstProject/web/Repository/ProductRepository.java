package com.firstProject.web.Repository;

import com.firstProject.web.Models.Category;
import com.firstProject.web.Models.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductRepository extends MongoRepository <Product,String> {

    List<Product> findByBrand(String brand);
    List<Product> findByCategory (Category category);
    long countByBrand (String brand);
    boolean existsByNameAndBrand (String name,String brand);
    Product findByName (String name);



}
