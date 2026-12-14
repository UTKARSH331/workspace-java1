package com.example.demo;


import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private final PaymentService paymentService;

    // Constructor Injection
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void payThroughOrder() {

        paymentService.doPay();

        System.out.println("Payment processed through OrderService");
    }
}