package com.SpringBoot.rest.api.service;

import java.util.List;

import com.SpringBoot.rest.api.Dto.BookingDto;
import com.SpringBoot.rest.api.Entity.Booking;
import com.SpringBoot.rest.api.Entity.BookingStatus;

public interface BookingService {

	Booking createBooking(BookingDto bookingDto);

	List<Booking> getUserBookings(Long userId);

	List<Booking> getShowBookings(Long showId);

	Booking confirmBooking(Long id);

	Booking cancelBooking(Long id);

	List<Booking> getBookingByStatus(BookingStatus bookingStatus);

	

}
