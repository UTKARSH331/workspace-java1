package com.ecommerce.controller;
 


import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;

 
@Controller
@RequestMapping("/")
public class OrderController {

    private static final Pattern MOBILE_PATTERN = Pattern.compile("\\d{10,15}");
    private final OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String showPlaceOrderPage(Model model) {
        model.addAttribute("order", new Order());
        return "place-order";
    }

    @PostMapping("/place-order")
    public String placeOrder(@ModelAttribute("order") Order order, Model model) {
        String validationMessage = validate(order);
        if (validationMessage != null) {
            model.addAttribute("errorMessage", validationMessage);
            return "place-order";
        }

        Order savedOrder = orderService.placeOrder(order);
        model.addAttribute("order", savedOrder);
        return "order-success";
    }

    @GetMapping("/track-order")
    public String showTrackOrderPage() {
        return "track-order";
    }

    @PostMapping("/track-order")
    public String trackOrder(@RequestParam("orderId") String orderId, Model model) {
        if (orderId == null || orderId.isBlank()) {
            model.addAttribute("errorMessage", "Please enter an Order ID.");
            return "track-order";
        }

        Order order = orderService.getOrder(orderId);
        if (order == null) {
            model.addAttribute("errorMessage", "Order ID not found.");
            return "track-order";
        }

        model.addAttribute("order", order);
        return "track-order";
    }

    private String validate(Order order) {
        if (isBlank(order.getCustomerName())
                || isBlank(order.getMobileNumber())
                || isBlank(order.getProductName())
                || isBlank(order.getDeliveryAddress())) {
            return "All fields are mandatory.";
        }

        if (!MOBILE_PATTERN.matcher(order.getMobileNumber().trim()).matches()) {
            return "Mobile number must contain 10 to 15 digits.";
        }

        if (order.getQuantity() <= 0) {
            return "Quantity must be greater than zero.";
        }

        if (order.getCustomerName().trim().length() > 100
                || order.getMobileNumber().trim().length() > 15
                || order.getProductName().trim().length() > 150
                || order.getDeliveryAddress().trim().length() > 500) {
            return "One or more fields exceed the allowed length.";
        }
        return null;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
