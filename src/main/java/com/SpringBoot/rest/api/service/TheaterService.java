package com.SpringBoot.rest.api.service;

import java.util.List;

import com.SpringBoot.rest.api.Dto.TheaterDto;
import com.SpringBoot.rest.api.Entity.Theater;

public interface TheaterService {

	Theater addTheater(TheaterDto theaterDto);

	List<Theater> getTheaterByLocation(String location);

	Theater updateTheater(Long id, TheaterDto theaterDto);

	void deleteTheater(Long id);

}
