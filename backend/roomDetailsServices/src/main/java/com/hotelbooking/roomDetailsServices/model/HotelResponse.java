package com.hotelbooking.roomDetailsServices.model;

import lombok.Data;

@Data
public class HotelResponse {
	private String hotelId;
    private String name;
    private String city;
    private String address;
    private double rating;
}