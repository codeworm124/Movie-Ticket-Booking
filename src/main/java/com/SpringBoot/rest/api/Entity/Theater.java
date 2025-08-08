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

@Entity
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

	@Override
	public String toString() {
		return "Theater [theaterName=" + theaterName + ", theaterLocation=" + location + ", theaterCapacity="
				+ theaterCapacity + ", theaterScreenType=" + theaterScreenType + ", shows=" + shows + "]";
	}

	public String getTheaterName() {
		return theaterName;
	}

	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}

	public String getTheaterLocation() {
		return location;
	}

	public void setTheaterLocation(String theaterLocation) {
		this.location = theaterLocation;
	}

	public Integer getTheaterCapacity() {
		return theaterCapacity;
	}

	public void setTheaterCapacity(Integer capacity) {
		this.theaterCapacity = capacity;
	}

	public String getTheaterScreenType() {
		return theaterScreenType;
	}

	public void setTheaterScreenType(String theaterScreenType) {
		this.theaterScreenType = theaterScreenType;
	}

	public List<Shows> getShows() {
		return shows;
	}

	public void setShows(List<Shows> shows) {
		this.shows = shows;
	}
	
}
