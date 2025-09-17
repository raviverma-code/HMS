package com.AuthService.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.AuthService.JWT.Jwtfilter;
import com.AuthService.Service.CustomerUserDetailsService;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {  
	
	@Autowired
	private CustomerUserDetailsService customerUserDetailsService ;
	
	@Autowired
	private Jwtfilter jwtFilter ; 
	
	String[] publicEndpoints = {
			 "/api/v1/auth/**",
			 "/v3/api-docs/**",
                "/swagger-ui/**",
                "/swagger-ui.html",
                "/swagger-resources/**",
                "/webjars/**"
	};

//	--------------- password ko encode krta hai hexagonal form me for security purpose 
	@Bean
	public PasswordEncoder getEncoder() {
		
		return new BCryptPasswordEncoder();
	}
	
//	------- link ko allow krta hai withour password 
	@Bean
	public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{
		http.authorizeHttpRequests( 
		    		 auth-> {auth.requestMatchers(
		    				
		    				 publicEndpoints  // String Array List modify later after  7/31/25
			                  ).permitAll()
		    			       .requestMatchers("/api/v1/admin/welcome" ).hasRole("ADMIN") // onlu admin can access this URL"welcome"
		                       .anyRequest()
		                       .authenticated();	
		    		 
		    		 } )//.httpBasic();  //                      before token athentication codd this line remove
		                 .authenticationProvider(authProvider()).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); // call jwtfilter check token after login like second time you request to server 
		    		 
		    		  		 
		    		 
		    		 return http.csrf().disable().build();
		
	}
	
//	----------------------   user ke dwara diye gye pass ans username ko ko verification ke liye kam krta hai controller me 
	
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception{
		return config.getAuthenticationManager();
	}
	
//	return value go on authmanager 
	
	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(customerUserDetailsService);
		authProvider.setPasswordEncoder(getEncoder());
		
		return authProvider;
	}
	
	
}
