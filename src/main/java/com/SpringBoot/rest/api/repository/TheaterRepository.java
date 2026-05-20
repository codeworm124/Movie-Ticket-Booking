package com.SpringBoot.rest.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBoot.rest.api.Entity.Theater;

public interface TheaterRepository extends JpaRepository<Theater,Long>{

	Optional<List<Theater>> findByLocation(String location);



}
