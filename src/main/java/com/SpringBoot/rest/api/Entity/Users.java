package com.SpringBoot.rest.api.Entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table
public class Users implements UserDetails{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String username; // ✅ lowercase "u"

	private String password;
	private String email;
	
	@ElementCollection(fetch = FetchType.EAGER)
	private Set<String> roles;  //roles converted into simple granted aythority objects
	
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	@JsonIgnore   // (optional but recommended)
	private List<Booking> bookings;

	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	    return roles.stream()
	        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
	        .collect(Collectors.toList());
	}


	


	
}
