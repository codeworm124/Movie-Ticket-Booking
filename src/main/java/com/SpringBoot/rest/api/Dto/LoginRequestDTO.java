package com.SpringBoot.rest.api.Dto;

import lombok.Data;

@Data
public class LoginRequestDTO {

	private String username;
	
	
	private String password;
	private String email;
}
