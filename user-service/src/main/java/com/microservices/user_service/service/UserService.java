package com.microservices.user_service.service;

import com.microservices.user_service.dto.UserRequest;

public interface UserService {
    String register(UserRequest request);
    String login(UserRequest request);
}