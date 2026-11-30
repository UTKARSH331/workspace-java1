package com.irctc.booking;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.irctc.model.Booking;

@Controller
public class BookingTicket {
	
	@PostMapping("bookingTicket")
	@ResponseBody
	public String bookTicket(@ModelAttribute Booking booking) {
		
		System.out.println("train ticket booked DOB : " + booking.getDob());
		System.out.println("train ticket booked FROM : " + booking.getFrom());
		System.out.println("train ticket booked PAX Name : " + booking.getPaxName());

		System.out.println("train ticket booked TO : " + booking.getTo());
		System.out.println("train ticket booked NAME : " + booking.getTrainName());
		//System.out.println("train ticket booked : " + booking.);
		
		return "your ticket has been booked successfully";
	}

}
