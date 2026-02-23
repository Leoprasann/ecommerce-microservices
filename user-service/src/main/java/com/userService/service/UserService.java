package com.userService.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.userService.dto.RegisterRequest;
import com.userService.entity.User;
import com.userService.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	 
	 private final UserRepository userRepository;
	 private final BCryptPasswordEncoder passwordEncoder;

	 public String register(RegisterRequest request) {

		    if (userRepository.findByEmail(request.getEmail()).isPresent()) {
		        return "Email already exists";
		    }

		    User user = new User();
		    user.setEmail(request.getEmail());
		    user.setPassword(passwordEncoder.encode(request.getPassword()));
		    user.setRole("ROLE_USER");

		    userRepository.save(user);

		    return "User Registered Successfully";
		}
	 

}
