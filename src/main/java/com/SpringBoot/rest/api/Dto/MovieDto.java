package com.SpringBoot.rest.api.Dto;

import java.time.LocalDate;

<<<<<<< HEAD
import lombok.Data;
@Data
=======
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
public class MovieDto {

	private String name;
	private String description;
	private String genre;
	private Integer duration;
	private String language;
	private LocalDate releasedate;
<<<<<<< HEAD
	
	
=======
	@Override
	public String toString() {
		return "MovieDto [name=" + name + ", description=" + description + ", genre=" + genre + ", duration=" + duration
				+ ", language=" + language + ", releasedate=" + releasedate + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public Integer getDuration() {
		return duration;
	}
	public void setDuration(Integer duration) {
		this.duration = duration;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public LocalDate getReleasedate() {
		return releasedate;
	}
	public void setReleasedate(LocalDate releasedate) {
		this.releasedate = releasedate;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
}
