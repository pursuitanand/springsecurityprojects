package com.anand.springcloud.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.anand.springcloud.model.User;
import com.anand.springcloud.repos.UserRepo;
import com.anand.springcloud.security.SecurityService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class UserController {
	
	@Autowired
	private SecurityService securityService;
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@GetMapping("/showReg")
	public String showRegistrationPage() {
		return "registerUser";
		
	}
	@PostMapping("/registerUser")
	public String register(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		userRepo.save(user);
		return "login";
		
	}
	
	@GetMapping("/")
	public String showLoginPage() {
		return "login";
		
	}
	public String login(@RequestParam String email,String password, HttpServletRequest request,HttpServletResponse response) {
		boolean loginResponse = securityService.login(email, password,request,response);
		if(loginResponse) {
			return "index";
		}
		return "login";
		
	}

}
