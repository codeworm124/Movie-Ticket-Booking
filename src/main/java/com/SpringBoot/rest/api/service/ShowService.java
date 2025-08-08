package com.SpringBoot.rest.api.service;

import java.util.List;

import com.SpringBoot.rest.api.Dto.ShowDto;
import com.SpringBoot.rest.api.Entity.Shows;

public interface ShowService {

	Shows createShow(ShowDto showDto);

	List<Shows> getAllShows();

	List<Shows> getShowsByMovieId(Long movieId);

	List<Shows> getShowsByTheaterId(Long theaterId);

	Shows updateShow(Long id, ShowDto showDto);

	void deleteShow(Long id);

}
