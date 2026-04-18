package com.hotelbooking.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelbooking.userservice.model.RegisterRequest;
import com.hotelbooking.userservice.model.UserResponse;
import com.hotelbooking.userservice.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	 
	// here we are not doing field injection by keeping @Autiwired here, because field injection is not a good
	//practice. We are using @RequiredArgsConstructor annotation. This will do constructor injection at 
	//compile time
	//public UserController(UserService userService) {
    //	this.userService = userService;
	//}.
	private final UserService userService;
	
	@GetMapping("/hello")
	public String getUserService()
	{
//		return ResponseEntity.ok(userService.getUserProfile(userId));
		return "Server sunning";
	}
	
	@GetMapping("/getById/{userId}")
	public ResponseEntity<UserResponse> getUserProfile(@PathVariable String userId)
	{
//		return ResponseEntity.ok(userService.getUserProfile(userId));
		return null;
	}
	
	@PostMapping("/registration")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest registerRequest) {
	    return userService.register(registerRequest);
	}
//	public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest registerRequest)
//	{
//		return ResponseEntity.ok(userService.register(registerRequest));
//	}

}
