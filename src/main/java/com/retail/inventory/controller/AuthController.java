package com.retail.inventory.controller;

import com.retail.inventory.dto.ErrorResponse;
import com.retail.inventory.model.User;
import com.retail.inventory.security.JwtUtil;
import com.retail.inventory.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        try {
            String username = credentials.get("username");
            String password = credentials.get("password");

            if (username == null || password == null || username.isBlank() || password.isBlank()) {
                return ResponseEntity.status(401).body(ErrorResponse.builder()
                        .timestamp(Instant.now())
                        .status(401)
                        .error("Unauthorized")
                        .message("Username and password are required")
                        .build());
            }

            User user = authService.login(username, password);
            String token = jwtUtil.generateToken(user.getUsername(), user.getRole(), user.getId());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("id", user.getId());
            response.put("username", user.getUsername());
            response.put("role", user.getRole());
            response.put("fullName", user.getFullName());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            log.warn("Login failed for user: {}", credentials.get("username"), e);
            return ResponseEntity.status(401).body(ErrorResponse.builder()
                    .timestamp(Instant.now())
                    .status(401)
                    .error("Unauthorized")
                    .message(e.getMessage() != null ? e.getMessage() : "Authentication failed")
                    .build());
        }
    }
}
