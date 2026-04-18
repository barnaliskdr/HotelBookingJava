package com.hotelbooking.hotelservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelbooking.hotelservices.model.Hotel;
import com.hotelbooking.hotelservices.services.HotelService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/hotels")
@AllArgsConstructor
public class HotelserviceController {
	
	private final HotelService hotelService ;
	
	@GetMapping("/all")
	public ResponseEntity<List<Hotel>> getAllHotels()
	{
		List<Hotel> allHotels = hotelService.getAllHotels();
		return ResponseEntity.ok(allHotels);
	}

	@GetMapping("/getById/{hotelId}")
	public ResponseEntity<Hotel> getHotelById(@PathVariable("hotelId") String hotelId)
	{
		Hotel hotel = hotelService.getHotelById(hotelId);
		return ResponseEntity.ok(hotel);
	}
	
	@GetMapping("/getByLocation/{location}")
	public ResponseEntity<List<Hotel>> getHotelsByLocation(@PathVariable String location)
	{
		return null;
	}
	
//	@GetMapping("/getByPriceRange/{minRange}/{maxRange}")
//	public ResponseEntity<List<Hotel>> getHotelsByRoomPrice(
//	        @PathVariable float minRange,
//	        @PathVariable float maxRange)
//	{
//	    hotelService.getHotelByPriceRAnge(float minRange,float maxRange);
//	} 
	
	@GetMapping("/getHotelByNamendCity/{name}/{city}")
	public ResponseEntity<?> getHotels(@PathVariable("name") String name, @PathVariable("city") String city)
	{
		List<Hotel> hotelsByNameCity= hotelService.getHotelByNameCity(name, city);
		return ResponseEntity.ok(hotelsByNameCity);
		
	}
	
	
	@PostMapping("/createHotel")
	public ResponseEntity<?> createHotel(@Valid @RequestBody Hotel hotel)
	{
		Hotel createdHotel =  hotelService.createHotel(hotel);
		return ResponseEntity.ok(createdHotel);
	}
	
}
