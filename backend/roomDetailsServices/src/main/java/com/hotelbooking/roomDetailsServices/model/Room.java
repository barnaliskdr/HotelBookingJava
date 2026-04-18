package com.hotelbooking.roomDetailsServices.model;



import com.hotelbooking.roomDetailsServices.model.RoomType;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table(name="rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String roomId;

    private String hotelId;

    @ManyToOne
    @JoinColumn(name="room_type_id")
    private RoomType roomType;

    private String roomNumber;

    private int floor;

    private float bookingPrice;
    
    private String status;
//    
    private String bookingId;
    
    
}