package com.anand.spring.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	@GetMapping("/hello")
	public String Hello() {
		return "Spring Security Rocks!!";
	}
	@GetMapping("/bye")
	public String Bye() {
		return "Get lost!!";
	}

}
