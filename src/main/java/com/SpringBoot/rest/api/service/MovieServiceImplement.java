package com.SpringBoot.rest.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.SpringBoot.rest.api.Dto.MovieDto;
import com.SpringBoot.rest.api.Entity.Movies;
import com.SpringBoot.rest.api.repository.MovieRepository;

@Service
public class MovieServiceImplement implements MovieService{

	@Autowired
	MovieRepository movieRepository;
	
	public Movies addMovie(MovieDto movieDto) {
		
		Movies movie=new Movies();
<<<<<<< HEAD
		movie.setName(movieDto.getName());
=======
		movie.setTitle(movieDto.getName());
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		movie.setDescription(movieDto.getDescription());
		movie.setGenre(movieDto.getGenre());
		movie.setReleasedate(movieDto.getReleasedate());
		movie.setDuration(movieDto.getDuration());
		movie.setLanguage(movieDto.getLanguage());
		
		return movieRepository.save(movie);
	
	}


	@Override
	public List<Movies> getAllMovies() {
		
		return movieRepository.findAll();
	}


	@Override
	public List<Movies> getMoviesByGenre(String genre) {
		
		Optional<List<Movies>> listOfMovies=movieRepository.findByGenre(genre);  //Optional<List<Movies>> is used to safely handle the case when no movies are found for the given genre, avoiding potential null or NullPointerException.
		
		if(listOfMovies.isPresent()) {
			return listOfMovies.get(); //.get() is used to extract the list of movies from the Optional if it exists.
		}
		else {
			throw new RuntimeException("No Movies Found for Genre "+genre); 
		}
	}


	@Override
	public List<Movies> getMoviesByLanguage(String language) {
		
		Optional<List<Movies>> listOfMovies=movieRepository.findByLanguage(language);
		
		if(listOfMovies.isPresent()) {
			return listOfMovies.get();
		}
		else {
			throw new RuntimeException("No Movies Found for Language "+language);
		}
		
	}


	@Override
	public List<Movies> getAllMoviesByTitle(String title) {
		
		Optional<List<Movies>> listOfMovies=movieRepository.findByName(title);
		
		if(listOfMovies.isPresent()) {
			return listOfMovies.get();
		}
		else {
			throw new RuntimeException("No Movies Found for title "+title);
		}

	}


	@Override
	public Movies updateMovie(Long id, MovieDto movieDto) {
		
		Movies movie=movieRepository.findById(id).orElseThrow(()->new RuntimeException("No Movies Found for Id "+id));
        
		movie.setDescription(movieDto.getDescription());
		movie.setDuration(movieDto.getDuration());
		movie.setGenre(movieDto.getGenre());
		movie.setLanguage(movieDto.getLanguage());
		movie.setReleasedate(movieDto.getReleasedate());
<<<<<<< HEAD
		movie.setName(movieDto.getName());
=======
		movie.setTitle(movieDto.getName());
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		
		return movieRepository.save(movie);
	}


	@Override
	public void deleteMovie(Long id) {
		
		movieRepository.deleteById(id);
		
	}
	
	

}
