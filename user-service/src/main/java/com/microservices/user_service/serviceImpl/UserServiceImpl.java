package com.microservices.user_service.serviceImpl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.microservices.user_service.dto.UserRequest;
import com.microservices.user_service.entity.User;
import com.microservices.user_service.exception.DuplicateResourceException;
import com.microservices.user_service.exception.InvalidCredentialsException;
import com.microservices.user_service.exception.ResourceNotFoundException;
import com.microservices.user_service.repository.UserRepository;
import com.microservices.user_service.service.UserService;
import com.microservices.user_service.utility.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
 
	
    private final UserRepository repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    
    public UserServiceImpl(UserRepository repo,JwtUtil jwtUtil,PasswordEncoder passwordEncoder) {
    	
    	this.repo =repo;
    	this.jwtUtil=jwtUtil;
    	this.passwordEncoder =passwordEncoder;
		// TODO Auto-generated constructor stub
	}

    @Override
    public String register(UserRequest request) {

        repo.findByEmail(request.getEmail()).ifPresent(u -> {
            throw new DuplicateResourceException("Email already exists");
        });

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        repo.save(user);

        return "User Registered Successfully";
    }
    @Override
    public String login(UserRequest request) {

        User user = repo.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }}