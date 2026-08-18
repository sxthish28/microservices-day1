package com.example.orderservice.service;

import org.springframework.stereotype.Service;

import com.example.orderservice.client.PaymentServiceClient;
import com.example.orderservice.client.ProductServiceClient;
import com.example.orderservice.dto.ProductResponse;
import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService 
{
    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;
    private final PaymentServiceClient paymentServiceClient;

    public OrderServiceImpl(OrderRepository orderRepository,ProductServiceClient productServiceClient,PaymentServiceClient paymentServiceClient) 
    {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
        this.paymentServiceClient =paymentServiceClient;
    }

    @Override
    public Order createOrder(Long productId, int quantity) 
    {
        ProductResponse product = productServiceClient.getProductById(productId);
        String paymentResponse = paymentServiceClient.makePayment();

        System.out.println("Payment Response: " + paymentResponse);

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