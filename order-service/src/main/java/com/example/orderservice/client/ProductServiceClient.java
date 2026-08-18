package com.example.orderservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.example.orderservice.dto.ProductResponse;
import com.example.orderservice.exception.DownstreamServiceException;
import com.example.orderservice.exception.ProductNotFoundException;

@Component
public class ProductServiceClient 
{
    private final RestTemplate restTemplate;

    @Value("${product-service.url}")
    private String productServiceUrl;

    public ProductServiceClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ProductResponse getProductById(Long productId) 
    {
        String url = productServiceUrl+ "/api/products/"+ productId;

        try {
            return restTemplate.getForObject(url,ProductResponse.class);
        } 
        catch (HttpClientErrorException.NotFound ex) 
        {
            throw new ProductNotFoundException("Product not found with id: " + productId);
        } 
        catch (ResourceAccessException ex) 
        {
            throw new DownstreamServiceException("Product Service is currently unavailable");
        }
    }
}