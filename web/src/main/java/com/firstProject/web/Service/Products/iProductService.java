package com.firstProject.web.Service.Products;

import com.firstProject.web.Dto.ProductDto;
import com.firstProject.web.Models.Category;
import com.firstProject.web.Models.Product;
import com.firstProject.web.requestObjects.AddProductRequest;
import com.firstProject.web.requestObjects.UpdateProductRequest;

import java.util.List;

public interface iProductService {

    ProductDto addProduct (AddProductRequest product);
    List<Product> getAllProducts();
    Product GetProductById( String id);
    void deleteProduct(String id);

    ProductDto updateProduct(UpdateProductRequest product, String id);

    List<Product> getProductsByBrand(String brand);
    List<Product> getProductsByCategory (Category category);
    long countByBrand (String brand);
    boolean productExists (String name,String brand);



}
