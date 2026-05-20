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
<<<<<<< HEAD
import lombok.Data;

@Entity
@Data
=======

@Entity
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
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
	
	
	
	
<<<<<<< HEAD
	

	
=======
	@Override
	public String toString() {
		return "Booking [id=" + id + ", numberOfSeats=" + numberOfSeats + ", bookingtime=" + bookingtime + ", price="
				+ price + ", status=" + bookingStatus + ", seatNumbers=" + seatNumbers + ", user=" + user + ", show=" + show
				+ "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
		return bookingStatus;
	}

	public void setStatus(BookingStatus status) {
		this.bookingStatus = status;
	}

	public List<String> getSeatNumbers() {
		return seatNumbers;
	}

	public void setSeatNumbers(List<String> seatNumbers) {
		this.seatNumbers = seatNumbers;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Shows getShow() {
		return show;
	}

	public void setShow(Shows show) {
		this.show = show;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2

	
}
