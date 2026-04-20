package com.microservices.user_service.controller;

import org.springframework.web.bind.annotation.*;

import com.microservices.user_service.entity.User;
import com.microservices.user_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository repo;
    public UserController(UserRepository repo) {
    
    this.repo =repo;
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}