package com.bavraj.SpringSecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bavraj.SpringSecurity.entity.Users;
import com.bavraj.SpringSecurity.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	public List<Users> getAllUsers()
	{
		return userRepository.findAll();
	}

}
