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
<<<<<<< HEAD
import lombok.Data;

@Entity
@Data
=======

@Entity
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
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

<<<<<<< HEAD
	

=======
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return name;
	}

	public void setTitle(String title) {
		this.name = title;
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

	public List<Shows> getShow() {
		return show;
	}

	public void setShow(List<Shows> show) {
		this.show = show;
	}

	@Override
	public String toString() {
		return "Movies [id=" + id + ", title=" + name + ", description=" + description + ", genre=" + genre
				+ ", duration=" + duration + ", language=" + language + ", releasedate=" + releasedate + ", show="
				+ show + "]";
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
	
}
