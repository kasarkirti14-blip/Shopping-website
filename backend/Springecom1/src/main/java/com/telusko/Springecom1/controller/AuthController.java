package com.telusko.Springecom1.controller;

import com.telusko.Springecom1.model.dto.AuthRequest;
import com.telusko.Springecom1.model.dto.AuthResponse;
import com.telusko.Springecom1.model.dto.RegisterRequest;
import com.telusko.Springecom1.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register") // Full path banega: /api/v1/auth/register
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}