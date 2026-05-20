package com.SpringBoot.rest.api.Dto;

import java.time.LocalDateTime;

<<<<<<< HEAD
import lombok.Data;

@Data
=======
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
public class ShowDto {

	private LocalDateTime showtime;
	private Double price;
	private Long movieId;
	private Long theaterId;
<<<<<<< HEAD
	
=======
	@Override
	public String toString() {
		return "ShowDto [showtime=" + showtime + ", price=" + price + ", movieId=" + movieId + ", theaterId="
				+ theaterId + "]";
	}
	public LocalDateTime getShowtime() {
		return showtime;
	}
	public void setShowtime(LocalDateTime showtime) {
		this.showtime = showtime;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Long getMovieId() {
		return movieId;
	}
	public void setMovieId(Long movieId) {
		this.movieId = movieId;
	}
	public Long getTheaterId() {
		return theaterId;
	}
	public void setTheaterId(Long theaterId) {
		this.theaterId = theaterId;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
}
