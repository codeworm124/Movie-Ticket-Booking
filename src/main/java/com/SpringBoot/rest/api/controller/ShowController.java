package com.SpringBoot.rest.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.rest.api.Dto.ShowDto;
import com.SpringBoot.rest.api.Entity.Shows;
import com.SpringBoot.rest.api.service.ShowService;

@RestController
@RequestMapping("/api/show")
public class ShowController {

	@Autowired
	ShowService showService;

	@PostMapping("/createshow")
	public ResponseEntity<Shows> createShow(@RequestBody ShowDto showDto){
		
		return ResponseEntity.ok(showService.createShow(showDto));
	}
	
	@GetMapping("/getallshows")
	public ResponseEntity<List<Shows>> getAllShows(){
		
		return ResponseEntity.ok(showService.getAllShows());
	}
	@GetMapping("/getshowsbymovieid/{movieId}")
	public ResponseEntity<List<Shows>> getShowsByMovieId(@PathVariable  Long movieId){
		
		return ResponseEntity.ok(showService.getShowsByMovieId(movieId));
	}
	
	@GetMapping("/getshowsbytheaterid/{theaterId}")
    public ResponseEntity<List<Shows>> getShowsByTheaterId(@PathVariable Long theaterId){
		return ResponseEntity.ok(showService.getShowsByTheaterId(theaterId));
		
	}
	
	@PutMapping("/updateshow/{id}")
	public ResponseEntity<Shows> updateShow(@PathVariable Long id,@RequestBody ShowDto showDto){
		
		return ResponseEntity.ok(showService.updateShow(id,showDto));
	}
	
	@DeleteMapping("/deleteshow/{id}")
	public ResponseEntity<Void> deleteShow(@PathVariable Long id){
		
		showService.deleteShow(id);
		return ResponseEntity.ok().build();
	}
}
