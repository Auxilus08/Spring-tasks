package com.example.securelogin.dto;

import com.example.securelogin.entity.Role;
import com.example.securelogin.entity.User;

public record UserResponse(Long id, String username, Role role) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getRole());
    }
}
