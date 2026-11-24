package com.telusko.Springecom1.service;

import com.telusko.Springecom1.model.Role;
import com.telusko.Springecom1.model.User;
import com.telusko.Springecom1.model.dto.AuthRequest;
import com.telusko.Springecom1.model.dto.AuthResponse;
import com.telusko.Springecom1.model.dto.RegisterRequest;
import com.telusko.Springecom1.repo.UserRepo;
import com.telusko.Springecom1.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        Role userRole = (request.getRole() != null) ? request.getRole() : Role.ROLE_CUSTOMER;

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(userRole)
                .build();
        userRepo.save(user);
        String jwtToken = jwtService.generateToken(user);

        return AuthResponse.builder()
                .token(jwtToken)
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }

    public AuthResponse login(AuthRequest request) {
        System.out.println("=== LOGIN ATTEMPT START FOR EMAIL: " + request.getEmail() + " ===");

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));

        String jwtToken = jwtService.generateToken(user);

        System.out.println("=== LOGIN SUCCESSFUL FOR: " + user.getEmail() + " ===");

        return AuthResponse.builder()
                .token(jwtToken)
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}