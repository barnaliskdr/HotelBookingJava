package com.hotelbooking.hotelservices.exceptionhandler;

import java.time.LocalDateTime;

import lombok.Data;


@Data
public class ApiError {
	 private String message;
	 private int status;
	 private LocalDateTime timestamp;
}
