package com.AuthService.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.AuthService.Api.ApiResponse;
import com.AuthService.Dto.LoginDto;
import com.AuthService.Dto.UserDto;
import com.AuthService.Repository.UserRespository;
import com.AuthService.Service.AuthService;
import com.AuthService.Service.JwtServices;
import com.AuthService.entity.User;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	@Autowired
	private AuthService authService ;
	
	@Autowired
	private JwtServices jwtService ;
	
	@Autowired
	private UserRespository userRepo ;
	
	@Autowired
	private AuthenticationManager authManager;
	//-- http://localhost:8080/swagger-ui/index.html
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register( @RequestBody UserDto dto){
		ApiResponse<String> response = authService.Register(dto);
		return new ResponseEntity<>( response , HttpStatusCode.valueOf(response.getStatus()));
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> loginCheck(@RequestBody LoginDto loginDto){
		ApiResponse<String> response = new ApiResponse<>();
		
		UsernamePasswordAuthenticationToken token = 
				new UsernamePasswordAuthenticationToken( loginDto.getUsername() , loginDto.getPassword());
		
		try {
			Authentication authenticate = authManager.authenticate(token);
			if(authenticate.isAuthenticated()) {
				// JWT Token 
				String jwtToken = jwtService.genrateToken(loginDto.getUsername(), authenticate.getAuthorities().iterator().next().getAuthority());
				
				
				 response.setMessage("Login Sucessful");
				 response.setStatus(200);
				 response.setData(jwtToken);
				 return new ResponseEntity<>(response , HttpStatusCode.valueOf(response.getStatus()));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		 response.setMessage("Login Failed");
		 response.setStatus(200);
		 response.setData("User Credential Wrong ");
		 return new ResponseEntity<>(response , HttpStatusCode.valueOf(response.getStatus()));
	}
	
 	
	
	
	
}
