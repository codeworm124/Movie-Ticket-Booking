package com.SpringBoot.rest.api.Entity;

import java.time.LocalDate;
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
public class Movies {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private String language;
	private LocalDate releasedate;
	
	@OneToMany(mappedBy ="movie",fetch=FetchType.LAZY)//not compulsary to display show info when movies is displaying
	@JsonIgnore
	private List<Shows> show;

	

	
}
