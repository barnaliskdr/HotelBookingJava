package com.hotelbooking.bookingServices.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import com.hotelbooking.bookingServices.model.Booking;
import com.hotelbooking.bookingServices.model.BookingRequest;
import com.hotelbooking.bookingServices.services.BookingService;

@RestController
@RequestMapping("/book")
@AllArgsConstructor
public class BookingController {

	private BookingService bookingService;
	
	@PostMapping("/createBooking")
	public Booking createBooking(@Valid @RequestBody BookingRequest bookingReq)
	{
		
		return null;
	}
	
	
}
