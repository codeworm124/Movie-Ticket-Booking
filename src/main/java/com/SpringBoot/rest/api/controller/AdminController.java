<<<<<<< HEAD
	package com.SpringBoot.rest.api.controller;
=======
package com.SpringBoot.rest.api.controller;
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBoot.rest.api.Dto.RegisterDTO;
import com.SpringBoot.rest.api.Entity.Users;
import com.SpringBoot.rest.api.service.AuthenticationService;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

	@Autowired
	private AuthenticationService authenticationService;

	@PostMapping("/registeradminuser")
	public ResponseEntity<Users> registerAdminUser(@RequestBody RegisterDTO registerDTO){
		
		return ResponseEntity.ok(authenticationService.registerAdminUser(registerDTO));
	}
}
