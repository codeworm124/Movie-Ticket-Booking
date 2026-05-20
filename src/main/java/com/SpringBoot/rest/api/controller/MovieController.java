package com.SpringBoot.rest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.rest.api.Dto.MovieDto;
import com.SpringBoot.rest.api.Entity.Movies;
import com.SpringBoot.rest.api.MovieBookingApplication;
import com.SpringBoot.rest.api.service.MovieService;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    
	@Autowired
	private MovieService movieService;

    
	@PostMapping("/addmovie")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Movies> addMovie(@RequestBody MovieDto movieDto){
		
		Movies movie=movieService.addMovie(movieDto);
		return ResponseEntity.ok(movie);
		
	}
	
	@PutMapping("updatemovie/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Movies> updateMovie(@PathVariable Long id,@RequestBody MovieDto movieDto){
		
		return ResponseEntity.ok(movieService.updateMovie(id,movieDto));
	}
	
	@DeleteMapping("deletemovie/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
		
		movieService.deleteMovie(id);
		return ResponseEntity.ok().build(); //.build() → Ye batata hai ki response ke andar koi body nahi hogi, sirf status code bhejna hai.
	}
	
	@GetMapping("/getallmovies")
	public ResponseEntity<List<Movies>> getAllMovies(){
		List<Movies> movies=movieService.getAllMovies();
		return ResponseEntity.ok(movies);
		
	}
	
	@GetMapping("/getmoviebygenre")
	public ResponseEntity<List<Movies>> getMoviesByGenre(@RequestParam String genre){
		
		
		return ResponseEntity.ok(movieService.getMoviesByGenre(genre));
		
	}
	
	@GetMapping("/getmoviebylanguage")
	public ResponseEntity<List<Movies>> getMoviesByLanguage(@RequestParam String language){
	
		return ResponseEntity.ok(movieService.getMoviesByLanguage(language));
		
    }
	
	@GetMapping("/getmoviebytitle")
	public ResponseEntity<List<Movies>> getMoviesByTitle(@RequestParam String title){
		
		return ResponseEntity.ok(movieService.getAllMoviesByTitle(title));
	}
	
	
}
