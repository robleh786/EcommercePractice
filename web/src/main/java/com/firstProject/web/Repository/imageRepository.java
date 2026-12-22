package com.firstProject.web.Repository;

import com.firstProject.web.Models.Image;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface imageRepository extends MongoRepository <Image,String> {
}
