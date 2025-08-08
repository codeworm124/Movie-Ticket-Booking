package com.SpringBoot.rest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.rest.api.Dto.BookingDto;
import com.SpringBoot.rest.api.Entity.Booking;
import com.SpringBoot.rest.api.Entity.BookingStatus;
import com.SpringBoot.rest.api.service.BookingService;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

	@Autowired
	BookingService bookingService;
	
	@PostMapping("/createbooking") //This one is tough
	public ResponseEntity<Booking> createBooking(@RequestBody BookingDto bookingDto){
		
		return ResponseEntity.ok(bookingService.createBooking(bookingDto));
	}
	
	@GetMapping("/getuserbookings/{userId}")
	public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long userId){
		
		return ResponseEntity.ok(bookingService.getUserBookings(userId));
	}
	
	@GetMapping("/getshowbookings/{showId}")
	public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long showId){
		
		return ResponseEntity.ok(bookingService.getShowBookings(showId));
	}
	
	@PutMapping("/confirmbooking/{id}")
	public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
		
		return ResponseEntity.ok(bookingService.confirmBooking(id));
	}
	
	@PutMapping("/cancelbooking/{id}")
	public ResponseEntity<Booking> cancelBooking(@PathVariable Long id){
		
		return ResponseEntity.ok(bookingService.cancelBooking(id));
	}
	
	@GetMapping("/getbystatus/{bookingStatus}")
	public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus bookingStatus){
		
		return ResponseEntity.ok(bookingService.getBookingByStatus(bookingStatus));
	}
}
