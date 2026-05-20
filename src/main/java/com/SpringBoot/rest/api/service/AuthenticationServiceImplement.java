package com.SpringBoot.rest.api.service;


import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.SpringBoot.rest.api.Dto.LoginRequestDTO;
import com.SpringBoot.rest.api.Dto.LoginResponseDTO;
import com.SpringBoot.rest.api.Dto.RegisterDTO;
import com.SpringBoot.rest.api.Entity.Users;
import com.SpringBoot.rest.api.jwt.JwtService;
import com.SpringBoot.rest.api.repository.UserRepository;

@Service
public class AuthenticationServiceImplement implements AuthenticationService {

	@Autowired
	UserRepository userRepository;
    @Autowired
	private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    JwtService jwtService;
    
	@Override
	public Users registerNormalUser(RegisterDTO registerDTO) {
		
		if(userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
			throw new RuntimeException("User Already Registered");
		}
		Set<String> roles=new HashSet<>();
		roles.add("ROLE_USER");
		Users user=new Users();
		user.setUsername(registerDTO.getUsername());
		user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
		user.setRoles(roles);
		user.setEmail(registerDTO.getEmail());
		
		
		return userRepository.save(user);
	}
	
	@Override
	public Users registerAdminUser(RegisterDTO registerDTO) {
		
		if(userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
			throw new RuntimeException("User Already Registered");
		}
		Set<String> roles=new HashSet<>();
		roles.add("ROLE_ADMIN");
		roles.add("ROLE_USER");
		Users user=new Users();
		user.setUsername(registerDTO.getUsername());
		user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
		user.setRoles(roles);
		
		user.setEmail(registerDTO.getEmail());
		return userRepository.save(user);
	}

	@Override
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
		Users user=userRepository.findByUsername(loginRequestDTO.getUsername())
				.orElseThrow(()->new RuntimeException("User Not Found"));
		
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginRequestDTO.getUsername(), 
						loginRequestDTO.getPassword()
				     )
				);
		
		String token=jwtService.generatetoken(user);
		
		return LoginResponseDTO.builder()
				.jwtToken(token)
				.usernames(user.getUsername())
				.roles(user.getRoles())
				.build();
	}

	
	
	
	
	
}
