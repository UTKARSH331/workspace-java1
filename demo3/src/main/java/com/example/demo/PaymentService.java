package com.example.demo;


import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    public void doPay() {

        System.out.println("Payment successful");
    }
}