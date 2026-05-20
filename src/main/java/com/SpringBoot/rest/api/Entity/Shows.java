package com.SpringBoot.rest.api.Entity;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
<<<<<<< HEAD
import lombok.Data;

@Entity
@Data
=======

@Entity
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
@Table
public class Shows {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDateTime showtime;
	private Double price;
	
	@ManyToOne(fetch = FetchType.EAGER) //compulsary to display movie info when show is displaying
	@JoinColumn(name="movie_Id",nullable = false)
	private Movies movie;
	
<<<<<<< HEAD
=======
	@Override
	public String toString() {
		return "Shows [id=" + id + ", showtime=" + showtime + ", price=" + price + ", movie=" + movie + ", theater="
				+ theater + ", bookings=" + bookings + "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getShowtime() {
		return showtime;
	}

	public void setShowtime(LocalDateTime showtime) {
		this.showtime = showtime;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Movies getMovie() {
		return movie;
	}

	public void setMovie(Movies movie) {
		this.movie = movie;
	}

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2

	@ManyToOne(fetch = FetchType.EAGER) 
	@JoinColumn(name="theater_Id",nullable = false)
	private Theater theater;
	
	@OneToMany(mappedBy = "show", fetch = FetchType.LAZY) 
	@JsonIgnore
	private List<Booking> bookings;
	
}
