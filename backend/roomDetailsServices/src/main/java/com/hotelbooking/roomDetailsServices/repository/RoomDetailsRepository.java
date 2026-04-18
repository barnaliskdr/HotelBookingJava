package com.hotelbooking.roomDetailsServices.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelbooking.hotelservices.model.Hotel;
import com.hotelbooking.roomDetailsServices.model.Room;


public interface RoomDetailsRepository extends JpaRepository<Room, String> {

    List<Room> findByHotelId(String hotelId);

    List<Room> findByHotelIdAndRoomType_RoomTypeId(String hotelId, String roomTypeId);
    
    Optional<Room> findByRoomId(String roomId);

    List<Room> findByBookingPriceLessThanEqual(float price);

    boolean existsByHotelIdAndRoomNumber(String hotelId, String roomNumber);

	Optional<Room> findByHotelIdAndRoomNumber(String hotelId, String roomNumber);
}