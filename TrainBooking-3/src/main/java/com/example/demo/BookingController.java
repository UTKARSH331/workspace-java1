package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("irctc/booking")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
	
	
	
	public BookingController(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}



	@PostMapping("/create")
	public BookingResponse createTicket(@RequestBody BookingRequest bookingRequest) {
		
		BookingResponse response = bookingService.createTheTickets(bookingRequest);
		
		return response;
		
	}

}
