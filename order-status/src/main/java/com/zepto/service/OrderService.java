package com.zepto.service;

import org.springframework.stereotype.Service;

import com.zepto.order.response.OrderStatusResponse;

@Service
public class OrderService {
	
	public OrderStatusResponse getOrderStatus(String orderId) {
		System.out.println("orderId : " + orderId);
OrderStatusResponse orderstatusresponse = new OrderStatusResponse();
		
		orderstatusresponse.setMessage("order is been delevired");
		orderstatusresponse.setOrderId(orderId);
		orderstatusresponse.setOrderStatus("deleivered");
		return orderstatusresponse;
		
		
	}

}
