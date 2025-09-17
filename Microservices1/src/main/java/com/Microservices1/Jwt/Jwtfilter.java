package com.Microservices1.Jwt;


import java.io.IOException;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.Microservices1.Clients.AuthServiceeFeignClient;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class Jwtfilter extends OncePerRequestFilter {

	@Autowired
	private JwtServices jwtService;
	
	@Autowired
	private AuthServiceeFeignClient authServiceeFeignClient ;
   
//	@Autowired
//	private CustomerUserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		String authHeader = request.getHeader("Authorization"); // get token from header postman
	

		if (authHeader != null && authHeader.startsWith("Bearer ")) { // inside postman -> bearer token - then print
																		// Bearer jhdsjkhhjf....
			String jwt = authHeader.substring(7); // need to remove bearer keyword we need pure token code ,
		//	System.out.print(jwt);
			String username = jwtService.validateTokenAndRetrieveSubject(jwt); // validate token and return username from token
			
			    var userDetails =      authServiceeFeignClient.getUserDetails(username, authHeader); // call intrface of fiegn client then interface call authService microservice 

			    var authtoken = new UsernamePasswordAuthenticationToken(userDetails, null,Collections.singleton(new SimpleGrantedAuthority(userDetails.getRole()))); // set user details & Role

				authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // set request link ,
																									// we want to after
																									// login
				SecurityContextHolder.getContext().setAuthentication(authtoken); // send all data to security layer

			
		}

		filterChain.doFilter(request, response);
	}

}
