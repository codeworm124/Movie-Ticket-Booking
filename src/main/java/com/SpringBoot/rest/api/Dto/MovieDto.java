package com.SpringBoot.rest.api.Dto;

import java.time.LocalDate;

import lombok.Data;
@Data
public class MovieDto {

	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private String language;
	private LocalDate releasedate;
	
	
}
