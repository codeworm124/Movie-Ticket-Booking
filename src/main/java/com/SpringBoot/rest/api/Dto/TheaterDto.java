package com.SpringBoot.rest.api.Dto;

<<<<<<< HEAD
import lombok.Data;

@Data
=======
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
public class TheaterDto {

	
	private String theaterName;
	private String theaterLocation;
	private Integer theaterCapacity;
	private String theaterScreenType;
<<<<<<< HEAD
	
=======
	@Override
	public String toString() {
		return "TheaterDto [theaterName=" + theaterName + ", theaterLocation=" + theaterLocation + ", theaterCapacity="
				+ theaterCapacity + ", theaterScreenType=" + theaterScreenType + "]";
	}
	public String getTheaterName() {
		return theaterName;
	}
	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}
	public String getTheaterLocation() {
		return theaterLocation;
	}
	public void setTheaterLocation(String theaterLocation) {
		this.theaterLocation = theaterLocation;
	}
	public Integer getTheaterCapacity() {
		return theaterCapacity;
	}
	public void setTheaterCapacity(Integer theaterCapacity) {
		this.theaterCapacity = theaterCapacity;
	}
	public String getTheaterScreenType() {
		return theaterScreenType;
	}
	public void setTheaterScreenType(String theaterScreenType) {
		this.theaterScreenType = theaterScreenType;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
}
