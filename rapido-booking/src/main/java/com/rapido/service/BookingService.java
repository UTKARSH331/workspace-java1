package com.rapido.service;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rapido.entity.BookingEntity;
import com.rapido.repository.*;
import com.rapido.request.BookingRequest;
import com.rapido.response.BookingResponse;

@Service
public class BookingService {
	
	@Autowired
	BookingRepository bookingRepository;
	
	public BookingResponse doRideBooking(BookingRequest bookingRequest) {
		System.out.println("bookingRequest.doRideBooking..............");
		
		BookingEntity bookingEntity = new BookingEntity();
		
		bookingEntity.setCustomerName(bookingRequest.getCustomerName());
		bookingEntity.setDropLocation(bookingRequest.getDropLocation());
		bookingEntity.setPickupLocation(bookingRequest.getPickupLocation());
		bookingEntity.setEstimatedFare(bookingRequest.getEstimatedFare());
		bookingEntity.setVehicleType(bookingRequest.getVehicleType());
  
		
	 	BookingEntity bookiEntityResponse = bookingRepository.save(bookingEntity);
	 	
	 	if(bookiEntityResponse.getId() > 0) {
	 		System.out.println("Booking done.......and bookind is : " + bookiEntityResponse.getId());
	 	}
	 	
		return new BookingResponse();
	}
	

}
