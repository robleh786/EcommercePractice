package com.firstProject.web.Service.Category;


import com.firstProject.web.Models.Category;

import java.util.List;
import java.util.Optional;

public interface iCategoryService {

    Category addCategory (Category category);
    Category getCategoryById (String id);
    List<Category> getAllCategories();
    Category deleteCategory(String id);
    Optional<Category> findByName(String name);



}
