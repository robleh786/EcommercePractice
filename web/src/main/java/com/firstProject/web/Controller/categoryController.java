package com.firstProject.web.Controller;


import com.firstProject.web.Models.Category;
import com.firstProject.web.Repository.CategoryRepository;
import com.firstProject.web.Response.ApiResponse;
import com.firstProject.web.Service.Category.categoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class categoryController {

    private final CategoryRepository categoryRepository;
    private final categoryService categoryService;




    public categoryController(CategoryRepository categoryRepository, categoryService categoryService) {
        this.categoryRepository = categoryRepository;
        this.categoryService = categoryService;
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse> getAllCategories(){
        List<Category> categoryList =  categoryRepository.findAll();
        return ResponseEntity.ok().body(new ApiResponse("here are all the categories",categoryList));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCategory(@RequestBody Category name){
        Category category = categoryService.addCategory(name);
        return ResponseEntity.ok().body(new ApiResponse("we have added the category",category));

    }
    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse> deleteCategory(@PathVariable String id){
        Category category = categoryService.deleteCategory(id);
        return ResponseEntity.ok().body(new ApiResponse("the Category is delered",category));

    }
}
