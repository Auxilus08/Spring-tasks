package com.example.securelogin.dto;

public record AuthResponse(String token, String tokenType, long expiresInMs) {

    public AuthResponse(String token, long expiresInMs) {
        this(token, "Bearer", expiresInMs);
    }
}
