package com.hotelbooking.bookingServices.model;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class RoomResponse {
	private String roomId;

    private String hotelId;

    private String roomNumber;

    private int floor;

    private float bookingPrice;
}
