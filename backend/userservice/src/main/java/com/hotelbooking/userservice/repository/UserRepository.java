package com.hotelbooking.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hotelbooking.userservice.model.User;

public interface UserRepository extends JpaRepository<User, String> {

	boolean existsByEmail(String email);

}
