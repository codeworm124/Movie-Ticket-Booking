package com.SpringBoot.rest.api.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table
public class Theater {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String theaterName;
	private String location;
	private Integer theaterCapacity;
	private String theaterScreenType;
	
	@OneToMany(mappedBy = "theater",fetch = FetchType.LAZY)
	@JsonIgnore
	List<Shows> shows;

	
	
}
