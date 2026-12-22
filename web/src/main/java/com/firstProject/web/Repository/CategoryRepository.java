package com.firstProject.web.Repository;

import com.firstProject.web.Models.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CategoryRepository extends MongoRepository <Category,String> {

    Optional<Category> findByName(String name);
    Boolean existsByName (String name);
}
