package com.hotelbooking.bookingServices.services;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;


import com.hotelbooking.bookingServices.model.Booking;
import com.hotelbooking.bookingServices.model.BookingRequest;
import com.hotelbooking.bookingServices.model.BookingStatus;
import com.hotelbooking.bookingServices.model.HotelResponse;
import com.hotelbooking.bookingServices.model.RoomResponse;
import com.hotelbooking.bookingServices.model.UserResponse;
import com.hotelbooking.bookingServices.repository.BookingRepository;

import lombok.AllArgsConstructor;


@AllArgsConstructor
public class BookingService {
	
	private final BookingRepository bookingRepo;
	
	private final RestTemplate restTemplate;
	

	private final WebClient webClient = WebClient.create();
	
	public Booking createBookingService(BookingRequest bookingReq) 
	{
		try {
		String roomId = bookingReq.getRoomId();
		String hotelId = bookingReq.getHotelId();
		String userId = bookingReq.getUserId();
		LocalDateTime checkInDate = bookingReq.getCheckInDate();
		LocalDateTime checkOutDate = bookingReq.getCheckOutDate();
		
		String hotelUrl = "http://localhost:8083/hotels/getById/{hotelId}";
		String roomUrl = "http://localhost:8085/rooms/getRoomById/{roomId}";
		String userUrl = "http://localhost:8084/api/users/getById/{userId}";
		
		ResponseEntity<HotelResponse> hotelResponse =
		        restTemplate.exchange(
		                hotelUrl,
		                HttpMethod.GET,
		                null,
		                HotelResponse.class,
		                hotelId
		        ) ;
    	System.out.println("response: "+ hotelResponse);
    	HotelResponse hotel = hotelResponse.getBody();
    	
    	
    	ResponseEntity<RoomResponse> roomResponse =
		        restTemplate.exchange(
		                roomUrl,
		                HttpMethod.GET,
		                null,
		                RoomResponse.class,
		                roomId
		        ) ;
    	
    	RoomResponse room = roomResponse.getBody();
    	float price = room.getBookingPrice();
    	
    	System.out.println("room response:"+ room);
    	
    	
    	ResponseEntity<UserResponse> userResponse =
		        restTemplate.exchange(
		                userUrl,
		                HttpMethod.GET,
		                null,
		                UserResponse.class,
		                userId
		        ) ;
    	UserResponse user = userResponse.getBody();
    	System.out.println("room response:"+ user);
    	
    	if (hotel == null) {
    	    throw new RuntimeException("Hotel not found");
    	}
    	else if(room == null)
    	{
    		 throw new RuntimeException("Room not found");
    	}
    	else if(user == null)
    	{
    		throw new RuntimeException("User not found");
    	}
    	else {
				LocalDateTime createdAt = LocalDateTime.now();
				Booking booking = new Booking();
				booking.setHotelId(hotelId);
				booking.setRoomId(roomId);
				booking.setUserId(userId);
				booking.setCheckinDateTime(checkInDate);
				booking.setCheckinDateTime(checkOutDate);
				booking.setCreatedAt(createdAt);
				booking.setStatus(BookingStatus.CONFIRMED);
				booking.setTotalAmount(price);
				
				bookingRepo.save(booking);
    		}
		}
		catch(Exception ex)
		{
			throw new RuntimeException("Error while saving RoomType: " + ex.getMessage());
		}
		return null;
	}
	
//	public Booking createBookingService(BookingRequest bookingReq) {
//	  Mono<HotelResponse> hotelMono = webClient.get()
//	            .uri("http://localhost:8083/hotels/getById/{id}", bookingReq.getHotelId())
//	            .retrieve()
//	            .bodyToMono(HotelResponse.class);
//
//	    Mono<RoomResponse> roomMono = webClient.get()
//	            .uri("http://localhost:8085/rooms/getRoomById/{id}", bookingReq.getRoomId())
//	            .retrieve()
//	            .bodyToMono(RoomResponse.class);
//
//	    Mono<UserResponse> userMono = webClient.get()
//	            .uri("http://localhost:8084/api/users/getById/{id}", bookingReq.getUserId())
//	            .retrieve()
//	            .bodyToMono(UserResponse.class);
//
//	    return Mono.zip(hotelMono, roomMono, userMono)
//	            .map(tuple -> {
//	                HotelResponse hotel = tuple.getT1();
//	                RoomResponse room = tuple.getT2();
//	                UserResponse user = tuple.getT3();
//
//	                Booking booking = new Booking();
//	                booking.setHotelId(bookingReq.getHotelId());
//	                booking.setRoomId(bookingReq.getRoomId());
//	                booking.setUserId(bookingReq.getUserId());
//	                booking.setCheckinDateTime(bookingReq.getCheckInDate());
//	                booking.setCheckoutDateTime(bookingReq.getCheckOutDate());
//	                booking.setCreatedAt(LocalDateTime.now());
//	                booking.setStatus(BookingStatus.CONFIRMED);
//	                booking.setTotalAmount(room.getBookingPrice());
//
//	                return bookingRepo.save(booking);
//	            }).block(); // blocking only at final step
//	}
}
