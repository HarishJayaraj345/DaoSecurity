package com.security.DaoSecurity.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.security.DaoSecurity.model.Users;
import com.security.DaoSecurity.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class UserController {
	
	private UserService service;
	
	@PostMapping("/register")
	public String register(@RequestBody Users user) {
		return service.register(user);
	}
	
	@GetMapping("/user")
	public String Userpage() {
		return service.userpage();
	}
	
	@GetMapping("/admin")
	public String Adminpage() {
		return service.adminpage();
	}
	
	@GetMapping("/home")
	public String homepage() {
		return service.homepage();
	}
	
	@GetMapping("/history")
	public String histroy() {
		return service.historypage();
	}

}
