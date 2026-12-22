package com.firstProject.web.Service.Category;

import com.firstProject.web.Models.Category;
import com.firstProject.web.Repository.CategoryRepository;
import com.firstProject.web.Response.AlreadyExistsException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class categoryService implements iCategoryService{
    private final CategoryRepository categoryRepository;

    public categoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category addCategory(Category category) {
        return Optional.of(category).filter(c->!categoryRepository.existsByName(c.getName())).
                map(categoryRepository::save).
                orElseThrow(()->new AlreadyExistsException("Category was already found and exists"));
    }

    @Override
    public Category getCategoryById(String id) {
        return categoryRepository.findById(id).
                orElseThrow(()->new RuntimeException("could not find category"));
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category deleteCategory(String id) {
        categoryRepository.deleteById(id);
        return null;
    }

    @Override
    public Optional<Category> findByName(String name) {
        return categoryRepository.findByName(name);
    }
}
