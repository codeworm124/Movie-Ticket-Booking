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
import lombok.Data;

@Entity
@Data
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
	

	@ManyToOne(fetch = FetchType.EAGER) 
	@JoinColumn(name="theater_Id",nullable = false)
	private Theater theater;
	
	@OneToMany(mappedBy = "show", fetch = FetchType.LAZY) 
	@JsonIgnore
	private List<Booking> bookings;
	
}
