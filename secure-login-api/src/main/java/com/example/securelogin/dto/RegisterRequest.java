package com.example.securelogin.dto;

import com.example.securelogin.entity.Role;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// role is optional; the service defaults it to USER when omitted.
public record RegisterRequest(
        @NotBlank(message = "username is required") String username,
        @NotBlank(message = "password is required")
        @Size(min = 6, message = "password must be at least 6 characters") String password,
        Role role) {
}
