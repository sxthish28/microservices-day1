package com.example.orderservice.service;

import com.example.orderservice.entity.Order;

public interface OrderService 
{
	Order createOrder(Long productId, int quantity);
}
