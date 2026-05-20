package com.SpringBoot.rest.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringBoot.rest.api.Entity.Movies;

public interface MovieRepository extends JpaRepository<Movies, Long>{

	public Optional<List<Movies>> findByGenre(String genre);

	public Optional<List<Movies>> findByLanguage(String language);

	public Optional<List<Movies>> findByName(String name);

}
