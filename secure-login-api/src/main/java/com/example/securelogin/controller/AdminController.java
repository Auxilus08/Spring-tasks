package com.example.securelogin.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Every endpoint here is restricted to ROLE_ADMIN by SecurityConfig.
@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/password")
    public ResponseEntity<Map<String, String>> password(Authentication authentication) {
        return ResponseEntity.ok(Map.of(
                "requestedBy", authentication.getName(),
                "secret", "admin-only-protected-secret"));
    }
}
