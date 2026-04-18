package com.hotelbooking.hotelservices.services;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hotelbooking.hotelservices.exceptionhandler.ApiError;
import com.hotelbooking.hotelservices.exceptionhandler.HotelAlreadyExistsException;
import com.hotelbooking.hotelservices.exceptionhandler.NoHotelFoundException;
import com.hotelbooking.hotelservices.model.Hotel;
import com.hotelbooking.hotelservices.repository.HotelRepository;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepo;
    
    public Hotel createHotel(Hotel hotel) {
        if (hotelRepo.existsByNameAndCity(hotel.getName(), hotel.getCity())) {
            throw new HotelAlreadyExistsException("Hotel already exists in this location");
        }
        Hotel savedHotel = hotelRepo.save(hotel);
        return savedHotel;
    }

    
    public List<Hotel> getHotelByNameCity(String hotelName, String city) {
        List<Hotel> hotels = hotelRepo.findByNameAndCity(hotelName, city);
        if (hotels.isEmpty()) {
            throw new NoHotelFoundException("No hotel exists");
        }
        return hotels;
    }

    
    public List<Hotel> getAllHotels() {
    	List<Hotel> hotels = hotelRepo.findAll();
    	 if (hotels.isEmpty()) {
             throw new NoHotelFoundException("No hotel exists");
         }
        return hotels;
    }
    
    
    public Hotel getHotelById(String hotelId)
    {
    	Hotel hotel = hotelRepo.findByHotelId(hotelId);
    	return hotel;
    	
    }
}


//Lombok @AllArgsConstructor kicks in
//@AllArgsConstructor
//
//👉 Lombok generates constructor:
//
//public HotelService(HotelRepository hotelRepo) {
//    this.hotelRepo = hotelRepo;
//}