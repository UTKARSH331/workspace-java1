package com.zepto.order.status;

import org.apache.tomcat.util.log.UserDataHelper.Mode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.zepto.order.response.OrderStatusResponse;

@Controller
public class OrderController {
	
	@GetMapping("/orderstatus")
	//@ResponseBody
	public String orderStatusOfParcel(@RequestParam ("orderId") String orderId, Model model) {
		System.out.println("received request for orderId : " + orderId);
		
		OrderStatusResponse orderstatusresponse = new OrderStatusResponse();
		
		orderstatusresponse.setMessage("order is been delevired");
		orderstatusresponse.setOrderId(orderId);
		orderstatusresponse.setOrderStatus("deleivered");
		//orderstatusresponse.s
		
		model.addAttribute("orderresponse", orderstatusresponse);
		return "order-status";
	}

}
