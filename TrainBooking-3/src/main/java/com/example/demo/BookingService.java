package com.example.demo;

import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class BookingService {
	
	@Autowired
	BookingRepository bookingRepository;
	
	
	
	public BookingService(BookingRepository bookingRepository) {
		super();
		this.bookingRepository = bookingRepository;
	}
	public BookingResponse createTheTickets(@RequestBody BookingRequest bookingRequest) {
		
		BookingEntity b1 = new BookingEntity();
		
		b1.setAge(bookingRequest.getAge());
		b1.setDoj(bookingRequest.getDoj());
		b1.setFromStn(bookingRequest.getFromStn());
		b1.setName(bookingRequest.getName());
		b1.setToStn(bookingRequest.getToStn());
		b1.setPnr(generatePnr());
		
		BookingEntity response =  bookingRepository.save(b1);
		
		BookingResponse bookingresponse = new BookingResponse();
		
		if(response.getBookingId() > 0) {
			bookingresponse.setBookingDetails("created successfully your PNR : " + generatePnr());
			bookingresponse.setMessage("confirmed");
			bookingresponse.setResponseCode("200");
		}
		return bookingresponse;
		
		
		
	}
	public Long generatePnr() {
		SecureRandom random = new SecureRandom();
		
		Long number = 1000000000000l + (long) (random.nextDouble() * 90000000000l);
		return number;
	}

}
