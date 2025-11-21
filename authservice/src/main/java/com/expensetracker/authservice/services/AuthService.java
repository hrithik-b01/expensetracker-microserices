package com.expensetracker.authservice.services;


import com.expensetracker.authservice.dto.LoginRequest;
import com.expensetracker.authservice.dto.RegisterRequest;
import com.expensetracker.authservice.model.User;
import com.expensetracker.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final CustomUserDetailService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);
        return jwtService.generateToken(
                userDetailsService.loadUserByUsername(user.getEmail()));
    }

    public String login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtService.generateToken(
                userDetailsService.loadUserByUsername(user.getEmail()));
    }

    public Map<String, Object> validateToken(String token) {
        Map<String, Object> response = new HashMap<>();
        try {
            String username = jwtService.extractUsername(token);

            User user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            boolean isValid = jwtService.validateToken(token, user.getEmail());

            response.put("valid", isValid);
            response.put("email", user.getEmail());
            response.put("name", user.getName());
            response.put("userId", user.getId());
        } catch (Exception e) {
            response.put("valid", false);
            response.put("error", e.getMessage());
        }
        return response;
    }
}
