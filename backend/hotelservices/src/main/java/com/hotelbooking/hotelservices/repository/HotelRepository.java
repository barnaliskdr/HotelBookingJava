package com.hotelbooking.hotelservices.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotelbooking.hotelservices.model.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

	boolean existsByNameAndCity(String name, String city);

	List<Hotel> findByNameAndCity(String hotelName, String city);
	
	Hotel findByHotelId(String hotelId);

}