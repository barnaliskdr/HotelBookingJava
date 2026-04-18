package com.hotelbooking.hotelservices.exceptionhandler;


public class HotelAlreadyExistsException extends RuntimeException {

    public HotelAlreadyExistsException(String message) {
        super(message);
    }
}