package com.SpringBoot.rest.api.Entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Integer numberOfSeats;
	private LocalDateTime bookingtime;
	private Double price;
	private BookingStatus bookingStatus;
	
	@ElementCollection(fetch = FetchType.EAGER)//This tells JPA: “I want to store this list (seatNumbers) in a separate table because it’s a collection of simple values.
	@CollectionTable(name="booking_seat_numbers")//“Create a separate table named booking_seat_numbers to store the values of the list seatNumbers.”
	 private List<String> seatNumbers;//[a1,a2,a3...]                         //This table will have 2 columns:foreign key col1=bookingid & column2=seatNumbers
   
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="user_Id",nullable = false)//This foreign key column (user_id) cannot be NULL in the database.
	private Users user;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="show_Id",nullable =false)
	private Shows show;
	
	
	
	
	

	

	
}
