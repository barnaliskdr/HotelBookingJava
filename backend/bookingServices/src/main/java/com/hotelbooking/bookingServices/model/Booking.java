package com.hotelbooking.bookingServices.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Entity
@Data
@Table(name="bookings")
public class Booking {
	
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String bookingId;
	
	@NotNull
	private String roomId;
	@NotNull
	private String hotelId;
	@NotNull
    private String userId;
   
	@NotNull
    private LocalDateTime checkinDateTime;
	@NotNull
    private LocalDateTime checkoutDateTime;

    
    // CONFIRMED, CANCELLED, AVAILABLE
    @Enumerated(EnumType.STRING)
    private BookingStatus status;
    
    private float totalAmount;
    private LocalDateTime createdAt;
	
}
