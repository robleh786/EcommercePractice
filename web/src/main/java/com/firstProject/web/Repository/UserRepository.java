package com.firstProject.web.Repository;

import com.firstProject.web.Models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository <User,String> {


    User findByUsername(String username);
    User findByEmail (String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
