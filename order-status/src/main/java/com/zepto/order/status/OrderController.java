package com.zepto.order.status;

import org.apache.tomcat.util.log.UserDataHelper.Mode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.zepto.order.response.OrderStatusResponse;
import com.zepto.service.OrderService;

@Controller
public class OrderController {
	
	@Autowired
	OrderService orderservice;
	
	@GetMapping("/orderstatus")
	//@ResponseBody
	public ModelAndView orderStatusOfParcel(@RequestParam ("orderId") String orderId) {
		System.out.println("received request for orderId : " + orderId);
		
		
		/*
		 * // controller and service are in the same place
		 * OrderStatusResponse orderstatusresponse = new OrderStatusResponse();
		
		orderstatusresponse.setMessage("order is been delevired");
		orderstatusresponse.setOrderId(orderId);
		orderstatusresponse.setOrderStatus("deleivered");
		return orderstatusresponse;
		 */
		/*
		
		//orderstatusresponse.s
		// in the below code controller and servise is in different code place service in OrderService and controller is in OrderController  
		OrderStatusResponse orderstatusresponse = orderservice.getOrderStatus(orderId);
		
		model.addAttribute("orderresponse", orderstatusresponse);
		return "order-status";
		*/
		OrderStatusResponse orderstatusresponse = orderservice.getOrderStatus(orderId);
		ModelAndView modelAndView = new ModelAndView();
		
		modelAndView.setViewName("order-status");
		
		modelAndView.addObject("orderresponse", orderstatusresponse);
		return modelAndView ;
 		
	}

}
