package com.SpringBoot.rest.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBoot.rest.api.Dto.TheaterDto;
import com.SpringBoot.rest.api.Entity.Theater;
import com.SpringBoot.rest.api.repository.TheaterRepository;

@Service
public class TheaterServiceImplement implements TheaterService{

	@Autowired
	TheaterRepository theaterRepository;

	@Override
	public Theater addTheater(TheaterDto theaterDto) {
		Theater theater=new Theater();
		theater.setTheaterCapacity(theaterDto.getTheaterCapacity());
<<<<<<< HEAD
		theater.setLocation(theaterDto.getTheaterLocation());
=======
		theater.setTheaterLocation(theaterDto.getTheaterLocation());
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		theater.setTheaterName(theaterDto.getTheaterName());
		theater.setTheaterScreenType(theaterDto.getTheaterScreenType());
		return theaterRepository.save(theater);
	}

	@Override
	public List<Theater> getTheaterByLocation(String location) {
		
		Optional<List<Theater>> listOfTheater=theaterRepository.findByLocation(location);
		
		if(listOfTheater.isPresent()) {
			return listOfTheater.get();
		}
		else {
			throw new RuntimeException("No Theater found for the LOCATION entered: "+location);
		}
		
		
	}

	@Override
	public Theater updateTheater(Long id, TheaterDto theaterDto) {
		
		Theater theater=theaterRepository.findById(id).orElseThrow(()->new RuntimeException("No Theater found for ID entered: "+id));
		
		theater.setTheaterCapacity(theaterDto.getTheaterCapacity());
<<<<<<< HEAD
		theater.setLocation(theaterDto.getTheaterLocation());
=======
		theater.setTheaterLocation(theaterDto.getTheaterLocation());
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
		theater.setTheaterName(theaterDto.getTheaterName());
		theater.setTheaterScreenType(theaterDto.getTheaterScreenType());
		
		return theaterRepository.save(theater);
	}

	@Override
	public void deleteTheater(Long id) {
		theaterRepository.deleteById(id);
		
	}
}
