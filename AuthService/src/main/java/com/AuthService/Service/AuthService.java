package com.AuthService.Service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.AuthService.Api.ApiResponse;
import com.AuthService.Dto.UserDto;
import com.AuthService.Repository.UserRespository;
import com.AuthService.entity.User;

@Service
public class AuthService {

	@Autowired
	private UserRespository userRepo ;
	
	@Autowired
	private PasswordEncoder passEncoder ;
	
	public  ApiResponse<String> Register(UserDto dto){
		
		if(userRepo.existsByUsername(dto.getUsername())) {
			ApiResponse<String> response = new ApiResponse<>();
			response.setMessage("Register Faild");
			response.setStatus(201);
			response.setData("user Already Exist");
			return response ;
		}
		if(userRepo.existsByEmail(dto.getEmail())) {
			ApiResponse<String> response = new ApiResponse<>();
			response.setMessage("Register Faild");
			response.setStatus(201);
			response.setData("Email Already Exist");
			return response ;
		}
		
		User user = new User();
		BeanUtils.copyProperties(dto, user);
		user.setPassword(passEncoder.encode(dto.getPassword()));
		userRepo.save(user);
		
		ApiResponse<String> response = new ApiResponse<>();
		response.setMessage("Register Successful");
		response.setStatus(201);
		response.setData("Registration Done");
		return response ;
	}

	
}
