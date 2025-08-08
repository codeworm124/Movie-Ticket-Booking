package com.SpringBoot.rest.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBoot.rest.api.Entity.Shows;

public interface ShowRepository extends JpaRepository<Shows, Long>{

	Optional<List<Shows>> findByMovieId(Long movieId);

	Optional<List<Shows>> findByTheaterId(Long theaterId);

}
