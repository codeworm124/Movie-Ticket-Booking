package com.SpringBoot.rest.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.rest.api.Dto.LoginRequestDTO;
import com.SpringBoot.rest.api.Dto.LoginResponseDTO;
import com.SpringBoot.rest.api.Dto.RegisterDTO;
import com.SpringBoot.rest.api.Entity.Users;
import com.SpringBoot.rest.api.service.AuthenticationService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/registernormaluser")
	public ResponseEntity<Users> registerNormalUser(@RequestBody RegisterDTO registerDTO){
		
		return ResponseEntity.ok(authenticationService.registerNormalUser(registerDTO));
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}
}
