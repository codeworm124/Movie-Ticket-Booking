package com.SpringBoot.rest.api.service;

import com.SpringBoot.rest.api.Dto.LoginRequestDTO;
import com.SpringBoot.rest.api.Dto.LoginResponseDTO;
import com.SpringBoot.rest.api.Dto.RegisterDTO;
import com.SpringBoot.rest.api.Entity.Users;

public interface AuthenticationService {

	Users registerNormalUser(RegisterDTO registerDTO);

	Users registerAdminUser(RegisterDTO registerDTO);

	 
	 LoginResponseDTO login(LoginRequestDTO loginResponseDTO);

}
