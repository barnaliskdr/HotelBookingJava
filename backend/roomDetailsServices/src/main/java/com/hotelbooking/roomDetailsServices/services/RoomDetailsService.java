package com.hotelbooking.roomDetailsServices.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.hotelbooking.hotelservices.exceptionhandler.HotelAlreadyExistsException;
import com.hotelbooking.hotelservices.model.Hotel;
import com.hotelbooking.roomDetailsServices.model.CreateRoomRequest;
import com.hotelbooking.roomDetailsServices.model.HotelResponse;
import com.hotelbooking.roomDetailsServices.model.Room;
import com.hotelbooking.roomDetailsServices.model.RoomType;
import com.hotelbooking.roomDetailsServices.repository.RoomDetailsRepository;
import com.hotelbooking.roomDetailsServices.repository.RoomTypeRepository;

@Service
public class RoomDetailsService {

    @Autowired
    private RoomDetailsRepository roomRepository;

    @Autowired
    private RoomTypeRepository roomTypeRepository;

    @Autowired
    private RestTemplate restTemplate;
    
    
    public String getHotelIdByNamendCity(String hotelName, String city)
    {
//    	String url = "http://HOTEL-SERVICE/getHotelByNamendCity/{name}/{city}";
    	String url = "http://localhost:8083/hotels/getHotelByNamendCity/{hotelName}/{city}";

//    	HotelResponse hotel = restTemplate.getForObject(
//    	        url,
//    	        HotelResponse.class,
//    	        hotelName,city
//    	);
//
//        if (hotel == null) {
//            throw new RuntimeException("Hotel not found");
//        }
//
//        String hotelId = hotel.getId();
    	

    	System.out.println("url: "+url);
    	
    	ResponseEntity<List<HotelResponse>> response =
    	        restTemplate.exchange(
    	                url,
    	                HttpMethod.GET,
    	                null,
    	                new ParameterizedTypeReference<List<HotelResponse>>() {},
    	                hotelName,
    	                city
    	        );
    	System.out.println("response: "+response);
    	
    	List<HotelResponse> hotels = response.getBody();
    	
    	if (hotels == null || hotels.isEmpty()) {
    	    throw new RuntimeException("Hotel not found");
    	}

    	HotelResponse hotel = hotels.get(0);
    	String hotelId = hotel.getHotelId();
    	
        return hotelId;
    }
    
    public Room createRoom(CreateRoomRequest request) {

    	
    	String hotelName = request.getHotelName();
    	String city = request.getCity();

    	String hotelId = getHotelIdByNamendCity(hotelName, city);
    	
    	
        // 2. Check duplicate room
        if (roomRepository.existsByHotelIdAndRoomNumber(
                hotelId, request.getRoomNumber())) {
            throw new RuntimeException("Room already exists for this hotel");
        }

        // 3. Fetch RoomType
        RoomType roomType = roomTypeRepository
                .findByTypeName(request.getRoomType().getTypeName())
                .orElseThrow(() -> new RuntimeException("RoomType not found"));

        // 4. Create Room
        Room room = new Room();
        if(hotelId != null) 
        {
	        room.setHotelId(hotelId);
	        room.setRoomType(roomType);
	        room.setRoomNumber(request.getRoomNumber());
	        room.setFloor(request.getFloor());
	        room.setBookingPrice(request.getBookingPrice());
        }

        // 5. Save
        return roomRepository.save(room);
    }
    
    

    public List<Room> getRoomsByHotelId(String hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    public List<Room> getRoomsByHotelIdAndRoomType(String hotelId, String roomTypeId) {
        return roomRepository.findByHotelIdAndRoomType_RoomTypeId(hotelId, roomTypeId);
    }

    public List<Room> getRoomsByPrice(float price) {
    	
        return roomRepository.findByBookingPriceLessThanEqual(price);
    }
    
    public Optional<Room> getRoomById(String roomId)
    {
    	return roomRepository.findByRoomId(roomId);
    }

    public Room updateRoomStatus(String roomId, String status) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        // Only if you later add status field
        // room.setStatus(status);

        return roomRepository.save(room);
    }

	
	public Optional<Room> getRoomByRoomNumber(String hotelId, String roomNumber) {
		// TODO Auto-generated method stub
		Optional<Room> roomByRoomNumber = roomRepository.findByHotelIdAndRoomNumber(hotelId, roomNumber);
		return roomByRoomNumber;
	}


	public String createRoomType(RoomType roomType) {

	    if (roomTypeRepository.existsByTypeName(roomType.getTypeName())) {
	        throw new RuntimeException("RoomType already exists");
	    }

	    try {
	        RoomType savedRoomType = roomTypeRepository.save(roomType);
	        return savedRoomType.getRoomTypeId();
	    } catch (Exception e) {
	        throw new RuntimeException("Error while saving RoomType: " + e.getMessage());
	    }
	}

//	public @Nullable Optional<Room> getRoomByRoomNumber(String roomNumber) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//    
    
}