package com.SpringBoot.rest.api.Dto;

import java.time.LocalDateTime;
import java.util.List;

import com.SpringBoot.rest.api.Entity.BookingStatus;

import lombok.Data;

@Data
public class BookingDto {

	private Integer numberOfSeats;
	private LocalDateTime bookingtime;
	private Double price;
	private BookingStatus status;
	private Long userId;
	private Long showId;
	
	 private List<String> seatNumbers;
	
	
	
}
