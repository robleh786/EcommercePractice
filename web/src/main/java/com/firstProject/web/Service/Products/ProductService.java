package com.firstProject.web.Service.Products;

import com.firstProject.web.Dto.ProductDto;
import com.firstProject.web.Models.Category;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Repository.CategoryRepository;
import com.firstProject.web.Repository.ProductRepository;
import com.firstProject.web.Response.AlreadyExistsException;
import com.firstProject.web.Response.ResourceNotFoundException;
import com.firstProject.web.requestObjects.AddProductRequest;
import com.firstProject.web.requestObjects.UpdateProductRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements iProductService{
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository ;
    public ProductService(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public ProductDto addProduct(AddProductRequest product) {
        String name = product.getName().trim();

        if(productRepository.findByName(name) != null){
            System.out.println("category name is: " + productRepository.findByName(name));
            throw new AlreadyExistsException("this products already exists");
        }
        Category category = categoryRepository.findByName(product.getCategoryName()).orElseThrow(() -> new ResourceNotFoundException(
                "Category '" + product.getCategoryName() + "' not found"));

        Product newProduct = new Product();
        newProduct.setName(product.getName());
        newProduct.setInventory(product.getInventory());
        newProduct.setPrice(product.getPrice());
        newProduct.setCategory(category);
        newProduct.setStock(product.getStock());
        newProduct.setDescription(product.getDescription());
        productRepository.save(newProduct);
        return toDto(newProduct);

    }

    private ProductDto toDto(Product p) {
        ProductDto dto = new ProductDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setStock(p.getStock());
        dto.setCategoryName(p.getCategory().getName());
        return dto;
    }



    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product GetProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product could not be found"));
    }

    @Override
    public void deleteProduct(String id) {
        productRepository.deleteById(id);

    }



    @Override
    public ProductDto updateProduct(UpdateProductRequest product, String id) {
        Product existing = GetProductById(id);
        if(existing == null){
            throw new ResourceNotFoundException("the product your tyring to update does not exist");
        }
        Category category = categoryRepository.findByName(product.getCategoryName()).orElseThrow(()-> new ResourceNotFoundException("category could not be found"));


        existing.setBrand(product.getBrand());
        existing.setCategory(category);
        existing.setPrice(product.getPrice());
        existing.setInventory(product.getInventory());
        existing.setName(product.getName());
        productRepository.save(existing);

        return toDto(existing);

    }

    @Override
    public List<Product> getProductsByBrand(String brand){

        return productRepository.findByBrand(brand);
    }

    @Override
    public List<Product> getProductsByCategory(Category category){
        return productRepository.findByCategory(category);
    }

    public long countByBrand (String brand){
        return productRepository.countByBrand(brand);
    }

    public boolean productExists(String name, String brand){
        return productRepository.existsByNameAndBrand(name, brand);
    }
}
