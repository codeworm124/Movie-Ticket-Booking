package com.SpringBoot.rest.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.SpringBoot.rest.api.Dto.ShowDto;
import com.SpringBoot.rest.api.Entity.Booking;
import com.SpringBoot.rest.api.Entity.Movies;
import com.SpringBoot.rest.api.Entity.Shows;
import com.SpringBoot.rest.api.Entity.Theater;
import com.SpringBoot.rest.api.repository.MovieRepository;
import com.SpringBoot.rest.api.repository.ShowRepository;
import com.SpringBoot.rest.api.repository.TheaterRepository;

@Service
public class ShowServiceImplement implements ShowService{

	@Autowired
	ShowRepository showRepository;
	@Autowired
	MovieRepository movieRepository;
    @Autowired
	TheaterRepository theaterRepository;
    
    
	@Override
	public Shows createShow(ShowDto showDto) {
		Movies movie=movieRepository.findById(showDto.getMovieId())
				.orElseThrow(()->new RuntimeException("No Movie Found for Id:"+showDto.getMovieId()));
		
		Theater theater=theaterRepository.findById(showDto.getTheaterId())
				.orElseThrow(()->new RuntimeException("No Theater Found for Id:"+showDto.getTheaterId()));
		
		Shows shows=new Shows();
		shows.setMovie(movie);
		shows.setTheater(theater);
	    shows.setShowtime(showDto.getShowtime());
	    shows.setPrice(showDto.getPrice());
	    
	    return showRepository.save(shows);
	    
	}


	@Override
	public List<Shows> getAllShows() {
	   
		return showRepository.findAll();
	}


	@Override
	public List<Shows> getShowsByMovieId(Long movieId) {
		Optional<List<Shows>> listOfShows=showRepository.findByMovieId(movieId);
		if(listOfShows.isPresent()) {
			return listOfShows.get();
		}
		else {
			throw new RuntimeException("No Shows found for the entered MovieId:"+movieId);
		}
	}


	@Override
	public List<Shows> getShowsByTheaterId(Long theaterId) {
		
		Optional<List<Shows>> listOfShows=showRepository.findByTheaterId(theaterId);
		if(listOfShows.isPresent()) {
			return listOfShows.get();
		}
		else {
			throw new RuntimeException("No Shows found for the entered TheaterId:"+theaterId);
		}
		
	
	}


	@Override
	public Shows updateShow(Long id, ShowDto showDto) {
		Shows show=showRepository.findById(id)
				.orElseThrow(()->new RuntimeException("No Show Found for given id:"+id));
		Movies movie=movieRepository.findById(showDto.getMovieId())
				.orElseThrow(()->new RuntimeException("No Movie Found for Id:"+showDto.getMovieId()));
		Theater theater=theaterRepository.findById(showDto.getTheaterId())
				.orElseThrow(()->new RuntimeException("No Theater Found for Id:"+showDto.getTheaterId()));
		
		
		show.setMovie(movie);
		show.setPrice(showDto.getPrice());
		
		show.setShowtime(showDto.getShowtime());
		show.setTheater(theater);
		return showRepository.save(show);
	}


	@Override
	public void deleteShow(Long id) {
		
		if(!showRepository.existsById(id)) {
			throw new RuntimeException("No Show Found for given id:"+id);
		}
		
		List<Booking> bookings=showRepository.findById(id).get().getBookings();
		if(!bookings.isEmpty()) {
			throw new RuntimeException("Can't delete show with existing booking");
		}
		showRepository.deleteById(id);
		
	}
}
