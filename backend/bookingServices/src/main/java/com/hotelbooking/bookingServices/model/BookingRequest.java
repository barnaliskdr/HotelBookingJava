package com.hotelbooking.bookingServices.model;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BookingRequest {
	
	private String userId;
	private String roomId;
	private String hotelId;
	private LocalDateTime checkInDate;
	private LocalDateTime checkOutDate;
	
	
}
