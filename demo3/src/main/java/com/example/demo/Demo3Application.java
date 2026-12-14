package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Demo3Application {

    public static void main(String[] args) {

        // Start Spring Boot application
        ApplicationContext context =
                SpringApplication.run(Demo3Application.class, args);

        // Get OrderService bean from Spring container
        OrderService orders =
                context.getBean(OrderService.class);

        // Call payment method
        orders.payThroughOrder();
    }
}