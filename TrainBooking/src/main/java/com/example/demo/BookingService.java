package com.example.demo;

import java.net.SecureCacheResponse;
import java.security.SecureRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
	
	@Autowired
	private BookingRepository bookingRepository;


	public BookingService(BookingRepository bookingRepository) {
		super();
		this.bookingRepository = bookingRepository;
	}
	
       public BookingResponse createBookingTickets(BookingRequest bookingRequest) {
    	   
    	 BookingEntity  bookingEntity  = new BookingEntity();
    	 bookingEntity.setAge(bookingRequest.getAge());
    	 bookingEntity.setDoj(bookingRequest.getDoj());
    	 bookingEntity.setFromstn(bookingRequest.getFromstn());
    	 bookingEntity.setGender(bookingRequest.getGender());
    	 bookingEntity.setTostn(bookingRequest.getTostn());
    	 bookingEntity.setPnr(generatePnr());
    	
    	 BookingEntity response = bookingRepository.save(bookingEntity);
    	 
    	 BookingResponse bookingResponse = new BookingResponse();
    	 
    	 if(bookingEntity.getBookingId() > 0) {
    		 bookingResponse.setBookingDetails(" your booking is confirmed : pnr " + response.getPnr());
    		 bookingResponse.setMessage("confirmed Booking");
    		 bookingResponse.setResponseCode("200");
    	 }
    	 return bookingResponse;   	   
		
     	}
       
       private Long generatePnr() {
    	   SecureRandom random = new SecureRandom();
    	   long Number = 100000000000l + (long) (random.nextDouble() * 90000000000l);
    	   return Number;
       }
       

}
