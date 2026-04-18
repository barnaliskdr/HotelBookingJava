package com.hotelbooking.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Enumerated;
import lombok.Data;



@Data
public class UserResponse {
	
	private String id;
	private String name;
	private String email;
	private String password;
	private String contact;
	private UserRole role = UserRole.CUSTOMER;
}
