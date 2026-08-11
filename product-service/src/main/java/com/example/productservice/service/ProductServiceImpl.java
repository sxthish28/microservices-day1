package com.example.productservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.productservice.entity.Product;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService 
{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) 
    {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) 
    {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() 
    {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) 
    {
        return productRepository.findById(id)
        		.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }

    @Override
    public Product updateProduct(Long id, Product product) 
    {
        Product existingProduct = getProductById(id);

        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());

        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) 
    {
        productRepository.deleteById(id);
    }
}