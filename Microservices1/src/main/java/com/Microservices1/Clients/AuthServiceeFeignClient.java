package com.Microservices1.Clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.Microservices1.Dto.User;

@FeignClient(name = "AUTHSERVICEAPP")
public interface AuthServiceeFeignClient {

	@GetMapping("/api/v1/auth/get-user")
	User getUserDetails(@RequestParam("username") String username , @RequestHeader("Authorization") String token);
	
}
