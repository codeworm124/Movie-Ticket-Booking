package com.SpringBoot.rest.api.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBoot.rest.api.Dto.BookingDto;
import com.SpringBoot.rest.api.Entity.Booking;
import com.SpringBoot.rest.api.Entity.BookingStatus;
import com.SpringBoot.rest.api.Entity.Shows;
import com.SpringBoot.rest.api.Entity.Users;
import com.SpringBoot.rest.api.repository.BookingRepository;
import com.SpringBoot.rest.api.repository.ShowRepository;
import com.SpringBoot.rest.api.repository.UserRepository;

@Service
public class BookingServiceImplement implements BookingService{

	@Autowired
	BookingRepository bookingRepository;
	@Autowired
	ShowRepository showRepository;
	@Autowired
	UserRepository userRepository;
	 
	
	@Override
	public Booking createBooking(BookingDto bookingDto) {
		
		Shows show=showRepository.findById(bookingDto.getShowId())
				.orElseThrow(()->new RuntimeException("show not found"));
				
		if(!isSeatsAvailable(show.getId(),bookingDto.getNumberOfSeats())) {
			throw new RuntimeException("Not enough Seats are available");
		}
		
		if(bookingDto.getSeatNumbers().size()!=bookingDto.getNumberOfSeats()) {
			throw new RuntimeException("Seat numbers and number of seats must be equal..");
		}
		validateDuplicateSeats(show.getId(),bookingDto.getSeatNumbers());
		
		
		Users user=userRepository.findById(bookingDto.getUserId())
				.orElseThrow(()->new RuntimeException("Not user found of given id:"+bookingDto.getUserId()));
		Booking booking=new Booking();
<<<<<<< HEAD
		booking.setBookingStatus(BookingStatus.PENDING);
=======
		booking.setStatus(BookingStatus.PENDING);
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		
		booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
		booking.setPrice(calculateTotalAmount(show.getPrice(),bookingDto.getNumberOfSeats()));
		booking.setBookingtime(LocalDateTime.now());
		booking.setSeatNumbers(bookingDto.getSeatNumbers());
		booking.setUser(user);
		booking.setShow(show);
		
		return bookingRepository.save(booking);
	}

	private Double calculateTotalAmount(Double price, Integer numberOfSeats) {
		
		return price*numberOfSeats;
	}

	public void validateDuplicateSeats(Long showId, List<String> seatNumbers) {
	    // Find the show by ID
	    Shows show = showRepository.findById(showId)
	            .orElseThrow(() -> new RuntimeException("Show not found"));

	    // Step 1: Get all occupied seats (excluding cancelled bookings)
	    Set<String> occupiedSeats = new HashSet<>();
	    for (Booking booking : show.getBookings()) {
<<<<<<< HEAD
	        if (booking.getBookingStatus() != BookingStatus.CANCELLED) {
=======
	        if (booking.getStatus() != BookingStatus.CANCELLED) {
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
	            occupiedSeats.addAll(booking.getSeatNumbers());
	        }
	    }

	    // Step 2: Check if user's seats are already booked
	    List<String> duplicateSeats = new ArrayList<>();
	    for (String seat : seatNumbers) {
	        if (occupiedSeats.contains(seat)) {
	            duplicateSeats.add(seat);
	        }
	    }

	    // Step 3: If duplicate seats found, throw error
	    if (!duplicateSeats.isEmpty()) {
	        throw new RuntimeException("Seats are already booked: " + duplicateSeats);
	    }
	}
	
	
	
	private boolean isSeatsAvailable(Long showId, Integer numberOfSeats) {
	   
		Shows show=showRepository.findById(showId)
				.orElseThrow(()->new RuntimeException("Show not found"));
		
		int bookedSeats=0;
		for(Booking booking:show.getBookings()) {
<<<<<<< HEAD
			if(booking.getBookingStatus()!=BookingStatus.CANCELLED) {
=======
			if(booking.getStatus()!=BookingStatus.CANCELLED) {
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
				bookedSeats+=booking.getNumberOfSeats();
			}
		}
		
		return (show.getTheater().getTheaterCapacity() - bookedSeats)>=numberOfSeats;
			
	
		
	}

	@Override
	public List<Booking> getUserBookings(Long userId) {
		
		return bookingRepository.findByUserId(userId);
		
	}

	@Override
	public List<Booking> getShowBookings(Long showId) {
		
		
		return bookingRepository.findByShowId(showId);
	}
	

	@Override
	public Booking confirmBooking(Long id) {
		 Booking booking=bookingRepository.findById(id)
				 .orElseThrow(()->new RuntimeException("No Booking found for this Id:"+id));
		 
<<<<<<< HEAD
		 if(booking.getBookingStatus()!=BookingStatus.PENDING) {
			 throw new RuntimeException("Booking is not in pending state"); //while creating booking its status initially to PENDING
		 }
		 //payment process
		 booking.setBookingStatus(BookingStatus.CONFIRMED);
=======
		 if(booking.getStatus()!=BookingStatus.PENDING) {
			 throw new RuntimeException("Booking is not in pending state"); //while creating booking its status initially to PENDING
		 }
		 //payment process
		 booking.setStatus(BookingStatus.CONFIRMED);
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		 return bookingRepository.save(booking);
		 
	}

	@Override
	public Booking cancelBooking(Long id) {
		
		Booking booking=bookingRepository.findById(id)
				.orElseThrow(()->new RuntimeException("No Booking found for this Id:"+id));
		
		validateCancellation(booking);//can not cancel booking just before 2 hr of starting show 
<<<<<<< HEAD
		booking.setBookingStatus(BookingStatus.CANCELLED);
=======
		booking.setStatus(BookingStatus.CANCELLED);
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		return bookingRepository.save(booking); 
	}

	private void validateCancellation(Booking booking) {
		
		LocalDateTime showTime=booking.getShow().getShowtime();
		LocalDateTime deadLineTime=showTime.minusHours(2);
		
		if(LocalDateTime.now().isAfter(deadLineTime)) {
			throw new RuntimeException("Cannot cancel Booking");
		}
		
<<<<<<< HEAD
		if(booking.getBookingStatus()==BookingStatus.CANCELLED) {
=======
		if(booking.getStatus()==BookingStatus.CANCELLED) {
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
			throw new RuntimeException("Booking already been cancelled");
         }
	}

	@Override
	public List<Booking> getBookingByStatus(BookingStatus bookingStatus) {
	
		return bookingRepository.findByBookingStatus(bookingStatus);
		
	}

	
	
	

	
}
