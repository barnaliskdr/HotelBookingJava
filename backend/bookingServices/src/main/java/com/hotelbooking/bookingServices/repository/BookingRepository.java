package com.hotelbooking.bookingServices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelbooking.bookingServices.model.Booking;


public interface BookingRepository extends JpaRepository<Booking, String> {
	
	

}
