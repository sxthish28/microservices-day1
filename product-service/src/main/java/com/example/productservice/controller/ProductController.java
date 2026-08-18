package com.example.productservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.productservice.dto.ProductResponse;
import com.example.productservice.entity.Product;
import com.example.productservice.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController 
{
    private final ProductService productService;

    public ProductController(ProductService productService) 
    {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) 
    {
        return ResponseEntity.ok(productService.createProduct(product));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() 
    {

        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id) 
    {
    	 Product product = productService.getProductById(id);

    	 ProductResponse response = new ProductResponse();

    	 response.setId(product.getId());
    	 response.setName(product.getName());
    	 response.setPrice(product.getPrice());
    	 response.setQuantity(product.getQuantity());

    	 return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,@RequestBody Product product) 
    {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) 
    {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}