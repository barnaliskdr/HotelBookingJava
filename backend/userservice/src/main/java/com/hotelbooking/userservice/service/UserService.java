package com.hotelbooking.userservice.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hotelbooking.userservice.model.RegisterRequest;
import com.hotelbooking.userservice.model.User;
import com.hotelbooking.userservice.model.UserResponse;
import com.hotelbooking.userservice.repository.UserRepository;

import jakarta.validation.Valid;


@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;
	
//	public UserResponse register(@Valid RegisterRequest request)
//	{
//		
//		
//		if(userRepository.existsByEmail(request.getEmail()))
//		{
//			throw new RuntimeException("Email Already Exixts");
//		}
//		
//		User user = new User();
//		user.setName(request.getName());
//		user.setEmail(request.getEmail());
//		user.setPassword(request.getPassword());
//		
//		User savedUser = userRepository.save(user);
//		UserResponse userResponse = new UserResponse();
//		userResponse.setId(savedUser.getUserId());
//		userResponse.setName(savedUser.getName());
//		userResponse.setPassword(savedUser.getPassword());
//		userResponse.setEmail(savedUser.getEmail());
//		userResponse.setRole(savedUser.getRole());
//		
//		
//		return userResponse;
//	}
	
	
	public ResponseEntity<?> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {

            Map<String, String> error = new HashMap<>();
            error.put("message", "Email already exists");

            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(savedUser.getUserId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}



//package com.hotelbooking.userservice.service;
//
//import com.hotelbooking.userservice.model.RegisterRequest;
//import com.hotelbooking.userservice.model.User;
//import com.hotelbooking.userservice.model.UserResponse;
//
//import jakarta.validation.Valid;
//
//public class UserService {
//
////	public UserResponse getUserProfile(String userId) {
////		// TODO Auto-generated method stub
////		
////	}
//
//	public  UserResponse register(@Valid RegisterRequest request) {
//		
//		User user = new User();
//		return null;
//		
//	}
//	
// 
//}
