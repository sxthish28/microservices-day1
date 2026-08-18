package com.example.userservice.controller;

import org.springframework.web.bind.annotation.*;

import com.example.userservice.dto.UserResponse;

@RestController
@RequestMapping("/users")
public class UserController 
{
    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable Long id) 
    {
        return new UserResponse(id,"John","john@example.com");
    }
}