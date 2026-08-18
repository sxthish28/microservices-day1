package com.example.orderservice.controller;

import org.springframework.web.bind.annotation.*;

import com.example.orderservice.client.UserClient;
import com.example.orderservice.dto.UserResponse;

@RestController
@RequestMapping("/orders")
public class OrderController 
{
    private final UserClient userClient;

    public OrderController(UserClient userClient) {
        this.userClient = userClient;
    }

    @GetMapping("/{orderId}")
    public String getOrder(@PathVariable Long orderId) {

        UserResponse user = userClient.getUser(1001L);

        if (user == null) {
            return "User service is temporarily unavailable. Please try again later.";
        }

        return "Order " + orderId
                + " belongs to " + user.name();
    }
}