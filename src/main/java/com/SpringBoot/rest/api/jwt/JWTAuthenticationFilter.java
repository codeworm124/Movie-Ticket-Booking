package com.SpringBoot.rest.api.jwt;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.SpringBoot.rest.api.repository.UserRepository;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JwtService jwtService;
	@Autowired
	UserRepository userRepository;
	
	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
	    String path = request.getRequestURI();
	    return path.startsWith("/movie/swagger-ui") ||
	            path.startsWith("/movie/v3/api-docs") ||
	            path.startsWith("/movie/swagger-resources") ||
	            path.equals("/movie/swagger-ui.html") ||
	            path.startsWith("/movie/webjars/") ||
	            path.startsWith("/movie/v3/api-docs.yaml");
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		final String authHeader=request.getHeader("Authorization");
		final String jwtToken;
		final String username;
		
		if(authHeader==null || !authHeader.startsWith("Bearer")) {
			filterChain.doFilter(request, response);
			return;
		}
		//extract the JWT token from Header
		jwtToken=authHeader.substring(7);
		username=jwtService.extractUsername(jwtToken);
		
		//check if we have a useraname and no authentication exist yet
		if(username!= null && SecurityContextHolder.getContext().getAuthentication()==null) {
			var userdetails=userRepository.findByUsername(username)
					.orElseThrow(()->new RuntimeException("UserNot Found"));
			
			//validate the Token
			if(jwtService.isTokenValid(jwtToken,userdetails)) {
				
				

				List<SimpleGrantedAuthority> authorities = userdetails.getRoles().stream()
				    .map(SimpleGrantedAuthority::new)  // prefix is a must
				    .collect(Collectors.toList());


				
				UsernamePasswordAuthenticationToken authToken=
						new UsernamePasswordAuthenticationToken(userdetails,null,authorities);
				
				//set authentication details
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				//update the security context withauthentication
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
			
			
		}
		filterChain.doFilter(request, response);
	}

	
}
