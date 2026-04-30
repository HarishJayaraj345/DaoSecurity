package com.security.DaoSecurity.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.DaoSecurity.model.Users;
import com.security.DaoSecurity.repo.userRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	
	private userRepository repository;
	
	private PasswordEncoder encoder;

	public String register(Users user) {
		  user.setPaswd(encoder.encode(user.getPaswd()));
		  
		  user.setRole(user.getRole().toUpperCase());
		  repository.save(user);
		return "User registered";
	}

	public String userpage() {
		return "welcome user";
	}

	public String adminpage() {
		return "welcome admin";
	}

	public String homepage() {
		return "home page";
	}

	public String historypage() {
		return "history page";
	}

	

}
