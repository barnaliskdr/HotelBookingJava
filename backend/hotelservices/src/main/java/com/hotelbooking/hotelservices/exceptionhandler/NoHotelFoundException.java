package com.hotelbooking.hotelservices.exceptionhandler;

public class NoHotelFoundException extends RuntimeException {
	
	public NoHotelFoundException(String message)
	{
		super(message);
	}
}
