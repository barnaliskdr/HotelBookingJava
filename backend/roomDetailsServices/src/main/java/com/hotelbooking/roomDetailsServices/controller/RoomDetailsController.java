package com.hotelbooking.roomDetailsServices.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.hotelbooking.roomDetailsServices.model.CreateRoomRequest;
import com.hotelbooking.roomDetailsServices.model.Room;
import com.hotelbooking.roomDetailsServices.model.RoomType;
import com.hotelbooking.roomDetailsServices.services.RoomDetailsService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/rooms")
public class RoomDetailsController {
	
	private final RoomDetailsService roomservice;
	
	@GetMapping("/roomsByHotelId/{hotelId}")
    public ResponseEntity<List<Room>> getRoomByHotelId(@PathVariable String hotelId) {
        return ResponseEntity.ok(roomservice.getRoomsByHotelId(hotelId));
    }

    @GetMapping("/roomsByHotelNamendCategory/{hotelId}/{roomType}")
    public ResponseEntity<List<Room>> getRoomByHotelIdAndRoomType(
            @PathVariable String hotelId,
            @PathVariable String roomType) {

        return ResponseEntity.ok(
                roomservice.getRoomsByHotelIdAndRoomType(hotelId, roomType)
        );
    }

    @GetMapping("/roomsByBookingPrice/{price}")
    public ResponseEntity<List<Room>> getRoomByPrice(@PathVariable float price) {
    	System.out.println("price:"+price);
        return ResponseEntity.ok(roomservice.getRoomsByPrice(price));
    }
	

    @GetMapping("/roomsByRoomNumber/{hotelId}/{roomNumber}")
    public ResponseEntity<Room> getRoomByRoomNumber(@PathVariable("hotelId") String hotelId, @PathVariable("roomNumber") String roomNumber) {

        return roomservice.getRoomByRoomNumber(hotelId,roomNumber)
                .map(room -> ResponseEntity.ok(room))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
	
    @GetMapping("/getRoomById/{roomId}")
    public ResponseEntity<?> getByRoomID(@Valid @RequestBody String roomId)
    {
    	return ResponseEntity.ok(roomservice.getRoomById(roomId));
    }
    
	@PostMapping("/createRoom")
	public ResponseEntity<?> createRoom(@Valid @RequestBody CreateRoomRequest createRoomRequest)
	{
		return ResponseEntity.ok(roomservice.createRoom(createRoomRequest));
	}
	
	@PostMapping("/createRoomType")
	public ResponseEntity<?> createRoomType(@Valid @RequestBody RoomType roomType)
	{
		return ResponseEntity.ok(roomservice.createRoomType(roomType));
	}
	
}
 