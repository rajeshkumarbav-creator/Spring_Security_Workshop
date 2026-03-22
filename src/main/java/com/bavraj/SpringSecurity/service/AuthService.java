package com.bavraj.SpringSecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bavraj.SpringSecurity.dto.LoginDTO;
import com.bavraj.SpringSecurity.dto.RegisterDTO;
import com.bavraj.SpringSecurity.entity.Users;
import com.bavraj.SpringSecurity.repository.UserRepository;

@Service
public class AuthService {
	@Autowired
	UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AuthenticationManager authenticationManager;
	public String register(RegisterDTO input)
	{
		Users users=new Users();
		users.setName(input.getName());
		users.setEmail(input.getEmail());
		users.setPassword(passwordEncoder.encode(input.getPassword()));
		if(users!=null)
		{
		userRepository.save(users);
		return "User Added successfully";
		}
		else
			return "USer not saved";
		
		
	}
	public Users login(LoginDTO input)
	{
		Users user = userRepository.findByEmail(input.getEmail());

		if (user != null && passwordEncoder.matches(input.getPassword(), user.getPassword())) {
			authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(
							input.getEmail(), input.getPassword()));
			return user;
		}

		return null;
	}

}
