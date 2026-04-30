package com.security.DaoSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.security.DaoSecurity.dto.UserRequestDto;

@RestController
public class AuthController {
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@PostMapping("/authenticate")
	public String generateToken(@RequestBody UserRequestDto user) {
		try {
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPaswd()));
		}
		catch(Exception e) {
			throw e;
		}
		return "token generated";
	}

}
