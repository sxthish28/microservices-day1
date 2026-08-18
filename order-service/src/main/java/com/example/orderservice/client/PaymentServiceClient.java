package com.example.orderservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;


@Component
public class PaymentServiceClient 
{
    private final RestTemplate restTemplate;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    @Value("${payment-service.url}")
    private String paymentServiceUrl;
    
    public PaymentServiceClient(RestTemplate restTemplate, CircuitBreakerFactory<?, ?> circuitBreakerFactory) 
    {
        this.restTemplate = restTemplate;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }


    public String makePayment() 
    {
        CircuitBreaker circuitBreaker = circuitBreakerFactory.create("paymentService");

        return circuitBreaker.run(() -> 
        {
                    int maxAttempts = 3;
                    for (int attempt = 1; attempt <= maxAttempts; attempt++) 
                    {
                        try {
                            System.out.println("Payment attempt from Order Service: "+ attempt);

                            String url =paymentServiceUrl + "/api/payments";

                            return restTemplate.postForObject(url, null, String.class);

                        } catch (Exception e) {
                            System.out.println("Payment failed on attempt "+ attempt);

                            if (attempt == maxAttempts) {
                                throw e;
                            }
                        }
                    }
                    throw new RuntimeException("Payment failed");
                },

                throwable -> {
                    System.out.println("Circuit Breaker Fallback: Payment Service unavailable");
                    return "Payment service is temporarily unavailable. Please try again later.";
                }
        );
    }
}