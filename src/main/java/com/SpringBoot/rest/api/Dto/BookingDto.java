package com.SpringBoot.rest.api.Dto;

import java.time.LocalDateTime;
import java.util.List;

import com.SpringBoot.rest.api.Entity.BookingStatus;

public class BookingDto {

	private Integer numberOfSeats;
	private LocalDateTime bookingtime;
	private Double price;
	private BookingStatus status;
	private Long userId;
	private Long showId;
	
	 private List<String> seatNumbers;
	
	
	public List<String> getSeatNumbers() {
		return seatNumbers;
	}
	public void setSeatNumbers(List<String> seatNumbers) {
		this.seatNumbers = seatNumbers;
	}
	@Override
	public String toString() {
		return "BookingDto [numberOfSeats=" + numberOfSeats + ", bookingtime=" + bookingtime + ", price=" + price
				+ ", status=" + status + ", userId=" + userId + ", showId=" + showId + "]";
	}
	public Integer getNumberOfSeats() {
		return numberOfSeats;
	}
	public void setNumberOfSeats(Integer numberOfSeats) {
		this.numberOfSeats = numberOfSeats;
	}
	public LocalDateTime getBookingtime() {
		return bookingtime;
	}
	public void setBookingtime(LocalDateTime bookingtime) {
		this.bookingtime = bookingtime;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public BookingStatus getStatus() {
		return status;
	}
	public void setStatus(BookingStatus status) {
		this.status = status;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getShowId() {
		return showId;
	}
	public void setShowId(Long showId) {
		this.showId = showId;
	}
}
