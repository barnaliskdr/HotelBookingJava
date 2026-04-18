package com.hotelbooking.userservice.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
//@Data   //creates setter getter
public class RegisterRequest {
	
	@NotBlank(message="Email is required")
	@Email(message="Invalid email format")
	private String email;
	
	@NotBlank(message="Name is required")
	private String name;
	
	@NotBlank(message="password is required")
	@Size(min = 6, message= "Password must be of 6 characters long")
	private String password;
	
	private String contact;
}
