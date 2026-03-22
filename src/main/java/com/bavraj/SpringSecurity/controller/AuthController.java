package com.bavraj.SpringSecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bavraj.SpringSecurity.dto.LoginDTO;
import com.bavraj.SpringSecurity.dto.RegisterDTO;
import com.bavraj.SpringSecurity.entity.Users;
import com.bavraj.SpringSecurity.service.AuthService;
import com.bavraj.SpringSecurity.service.JwtService;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class AuthController {
	@Autowired
	private AuthService authService;
	@Autowired
	private JwtService jwtService;
	
	@PostMapping("/register")
    public String register(@RequestBody RegisterDTO registerDto) {
		System.out.println("registerDto object:"+registerDto);
       return authService.register(registerDto);
    }
	
	@PostMapping("/login")
	public String login(@RequestBody LoginDTO loginDto) {
		System.out.println("loginDto object:"+loginDto);
		Users user = authService.login(loginDto);
		String token = jwtService.generateToken(user);
		return token;
	}
	

}
