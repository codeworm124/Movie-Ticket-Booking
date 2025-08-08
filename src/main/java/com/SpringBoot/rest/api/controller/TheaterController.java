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

import com.SpringBoot.rest.api.Dto.TheaterDto;
import com.SpringBoot.rest.api.Entity.Theater;
import com.SpringBoot.rest.api.service.TheaterService;

@RestController
@RequestMapping("/api/theater")
public class TheaterController {

	@Autowired
	TheaterService theaterService;
	
	@PostMapping("/addtheater")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Theater> addTheater(@RequestBody TheaterDto theaterDto){
		
		return ResponseEntity.ok(theaterService.addTheater(theaterDto));
		
	}
	
	@GetMapping("/gettheaterbylocation")
	public ResponseEntity<List<Theater>> getTheaterByLocation(@RequestParam String location){
		
		return ResponseEntity.ok(theaterService.getTheaterByLocation(location));
	}
	
	@PutMapping("/updatetheater/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Theater> updateTheater(@PathVariable Long id,@RequestBody TheaterDto theaterDto){
		
		return ResponseEntity.ok(theaterService.updateTheater(id,theaterDto));
	}
	
	@DeleteMapping("/deletetheater/{id}")
	public ResponseEntity<Void> deleteTheater(@PathVariable Long id){
		
		theaterService.deleteTheater(id);
		return ResponseEntity.ok().build();
	}
}
