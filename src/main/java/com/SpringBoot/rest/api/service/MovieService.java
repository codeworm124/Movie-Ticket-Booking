package com.SpringBoot.rest.api.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.SpringBoot.rest.api.Dto.MovieDto;
import com.SpringBoot.rest.api.Entity.Movies;

public interface MovieService {

	Movies addMovie(MovieDto movieDto);

	List<Movies> getAllMovies();

	List<Movies> getMoviesByGenre(String genre);

	List<Movies> getMoviesByLanguage(String language);

	List<Movies> getAllMoviesByTitle(String title);

	Movies updateMovie(Long id, MovieDto movieDto);

	void deleteMovie(Long id);

	

}
