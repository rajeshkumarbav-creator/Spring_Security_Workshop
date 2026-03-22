package com.bavraj.SpringSecurity.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bavraj.SpringSecurity.entity.Users;
import com.bavraj.SpringSecurity.service.UserService;

@RestController
@RequestMapping()
public class SpringSecurityController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/home")
	public String getMessage()
	{
	return "Welcome to Spring Security Home page....";	
	}
	
	@GetMapping("/index")
	public String getMessageIndex()
	{
	return "Welcome to Spring Security Index page....";	
	}
	@GetMapping("/getAllUsers")
	@PreAuthorize("hasRole('ADMIN')")
	public List<Users> getAllUsers()
	{
		return userService.getAllUsers();
 	}

}
