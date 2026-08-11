package com.example.orderservice.service;

import org.springframework.stereotype.Service;

import com.example.orderservice.client.ProductClient;
import com.example.orderservice.dto.ProductResponse;
import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService 
{
    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderServiceImpl(OrderRepository orderRepository,ProductClient productClient) 
    {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    @Override
    public Order createOrder(Long productId, int quantity) 
    {
        ProductResponse product = productClient.getProductById(productId);

        double totalPrice =product.getPrice() * quantity;

        Order order = new Order();

        order.setProductId(product.getId());
        order.setProductName(product.getName());
        order.setPrice(product.getPrice());
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }
}