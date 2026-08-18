package com.example.paymentservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController 
{    
    @PostMapping
    public String makePayment() throws InterruptedException 
    {
        System.out.println("Payment Service started processing...");

        Thread.sleep(10000); 

        System.out.println("Payment Service completed.");

        return "Payment processed successfully";
    }
}