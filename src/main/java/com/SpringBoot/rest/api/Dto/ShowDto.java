package com.SpringBoot.rest.api.Dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ShowDto {

	private LocalDateTime showtime;
	private Double price;
	private Long movieId;
	private Long theaterId;
	
}
