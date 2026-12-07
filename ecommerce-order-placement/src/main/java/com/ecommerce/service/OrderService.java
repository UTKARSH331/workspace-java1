package com.ecommerce.service;
  

import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dao.OrderDao;
import com.ecommerce.entity.Order;

 

@Service
public class OrderService {

    private final OrderDao orderDao;

    @Autowired
    public OrderService(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    @Transactional
    public Order placeOrder(Order order) {
        order.setOrderId(generateOrderId());
        order.setOrderDate(LocalDate.now());
        order.setOrderStatus("PLACED");
        orderDao.save(order);
        return order;
    }

    @Transactional(readOnly = true)
    public Order getOrder(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            return null;
        }
        return orderDao.findById(orderId.trim().toUpperCase(Locale.ROOT));
    }

    private String generateOrderId() {
        // ORD + 17 hexadecimal characters = 20 characters, matching VARCHAR(20).
        return "ORD" + UUID.randomUUID().toString()
                .replace("-", "")
                .substring(0, 17)
                .toUpperCase(Locale.ROOT);
    }
}
