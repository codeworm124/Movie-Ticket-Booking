package com.SpringBoot.rest.api.Entity;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

<<<<<<< HEAD
import com.fasterxml.jackson.annotation.JsonIgnore;

=======
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
import jakarta.persistence.ElementCollection;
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
public class Users implements UserDetails{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String username; // ✅ lowercase "u"

	private String password;
	private String email;
	
	@ElementCollection(fetch = FetchType.EAGER)
	private Set<String> roles;  //roles converted into simple granted aythority objects
	
<<<<<<< HEAD
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	@JsonIgnore   // (optional but recommended)
	private List<Booking> bookings;

	
=======
	@OneToMany
	List<Booking> bookings;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Set<String> getRoles() {
		return roles;
	}

	public void setRoles(Set<String> roles) {
		this.roles = roles;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
	    return roles.stream()
	        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
	        .collect(Collectors.toList());
	}


<<<<<<< HEAD
	
=======
	@Override
	public String getPassword() {
	    return password;
	}

	@Override
	public String getUsername() {
	    return username;
	}
>>>>>>> 91d87cb196341f4ce83d14d4e984e9cf791988c2


	
}
