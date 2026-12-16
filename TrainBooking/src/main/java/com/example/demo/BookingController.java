package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/irctc/train")
public class BookingController {
	
	@Autowired
	BookingService bookingService;
	
	@PostMapping("/booking")
	public BookingResponse book(@RequestBody BookingRequest bookingRequest) {
		BookingResponse bookingResponse = bookingService.createBookingTickets(bookingRequest);
		return bookingResponse;
	}

}
