package com.Microservices1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//@RequestMapping("/micro1")
@RestController
public class WelcomeController {

	@GetMapping("/message")
	public String getMessage() {
		return "Welcome" ;
	}
}
