package com.firstProject.web.Controller;


import com.firstProject.web.Dto.ProductDto;
import com.firstProject.web.Models.Product;
import com.firstProject.web.Response.ApiResponse;
import com.firstProject.web.Service.Products.ProductService;
import com.firstProject.web.requestObjects.AddProductRequest;
import com.firstProject.web.requestObjects.UpdateProductRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")

public class productController {

    private final ProductService productService ;

    public productController(ProductService productService) {
        this.productService = productService;
    }


    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addProduct(@Valid @RequestBody AddProductRequest product) {
        ProductDto created = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Product added", created));
    }


    @PutMapping("/updateProduct")
    public ResponseEntity<ApiResponse> updateProduct(@Valid @RequestBody UpdateProductRequest product ,@PathVariable String id){
        ProductDto updateProduct = productService.updateProduct(product,id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Product added", updateProduct));
    }

    @DeleteMapping("/deleteMapping")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable String id){
        productService.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Product added",id));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse> homePage(Model model){
        List<Product> productList = productService.getAllProducts() ;
        System.out.println("productList : " + productList);
        return ResponseEntity.ok().body(new ApiResponse("its ok",productList));
    }

}
