package com.microservices.user_service.dto;

public class AuthResponse {

    private String token;

    // ✅ Manual constructor (IMPORTANT)
    public AuthResponse(String token) {
        this.token = token;
    }

    // Getter
    public String getToken() {
        return token;
    }

    // Setter
    public void setToken(String token) {
        this.token = token;
    }
}