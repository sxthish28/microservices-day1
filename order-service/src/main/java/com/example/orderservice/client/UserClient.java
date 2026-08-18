package com.example.orderservice.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.orderservice.dto.UserResponse;

@Service
public class UserClient 
{
    private final RestClient restClient;

    public UserClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public UserResponse getUser(Long id) {

        try {
            return restClient.get()
                    .uri("/users/{id}", id)
                    .retrieve()
                    .body(UserResponse.class);

        } catch (Exception e) {

            System.out.println("User Service unavailable: " + e.getMessage());

            return null;
        }
    }
}