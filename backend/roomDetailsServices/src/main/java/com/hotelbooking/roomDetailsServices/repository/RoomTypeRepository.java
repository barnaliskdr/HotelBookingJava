package com.hotelbooking.roomDetailsServices.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelbooking.hotelservices.model.Hotel;
import com.hotelbooking.roomDetailsServices.model.Room;
import com.hotelbooking.roomDetailsServices.model.RoomType;


public interface RoomTypeRepository extends JpaRepository<RoomType, String> {

//    Optional<RoomType> findByRoomType(RoomType roomType);
    
    Optional<RoomType> findByRoomTypeId(String roomTypeId);
    
    Optional<RoomType> findByTypeName(String typeName);

	boolean existsByTypeName(String typeName);


}