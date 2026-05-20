package com.SpringBoot.rest.api.Dto;

<<<<<<< HEAD
import lombok.Data;

@Data
public class LoginRequestDTO {

	private String username;
	
	
=======
public class LoginRequestDTO {

	private String username;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
	private String password;
	private String email;
}
