package com.hotelbooking.roomDetailsServices.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class CreateRoomRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
    private String roomId;
	
	private String hotelName;
	
	private String city;

    private RoomType roomType;

    private String roomNumber;

    private int floor;

    private float bookingPrice;

//    private String status;
}
