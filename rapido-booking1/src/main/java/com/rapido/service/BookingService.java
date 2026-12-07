package com.rapido.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rapido.entity.BookingEntity;
import com.rapido.repository.BookingRepository;
import com.rapido.request.BookingRequest;
import com.rapido.response.BookingResponse;

@Service
public class BookingService {
	@Autowired
	BookingRepository bookingRepository;
	
     public BookingResponse doRideBooking(BookingRequest bookingRequest) {
    	 
    	 BookingEntity bookingEntity = new BookingEntity(); 
    	 
    	 bookingEntity.setCustomerName(bookingRequest.getCustomerName());
    	 bookingEntity.setDropLocation(bookingRequest.getDropLocation());
    	 bookingEntity.setEstimatedFare(bookingRequest.getEstimatedFare());
    	 bookingEntity.setPickupLocation(bookingRequest.getPickupLocation());
    	 bookingEntity.setVehicleType(bookingRequest.getVehicleType());
    	 
           BookingEntity bookingEntity2Response =	 bookingRepository.save(bookingEntity);
    	 
    	 System.out.println("BookingService.doRideBooking():::::::::::::");
    	 
    	 if(bookingEntity2Response.getId() > 0) {
    		 System.out.println(" Booking done and booking Id is >>>> : " + bookingEntity2Response.getId());
    	 }
    	 BookingResponse response = new BookingResponse();
    	// response.setBookingId(bookingEntity2Response.getId() + " ");
    	 // response.setBookingStatus("Confirmed");
    	 // response.setCustomerName(bookingEntity2Response.getCustomerName());
    	 
    	// response.setBookingId(bookingEntity2Response.getId());
    	 
    	 
    	 
		return response;
	 

	}	

}
