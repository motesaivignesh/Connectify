package com.connectify.connectify.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.connectify.connectify.dto.SignupRequest;
import com.connectify.connectify.dto.SignupResponse;
import com.connectify.connectify.dto.LoginRequest;
import com.connectify.connectify.dto.LoginResponse;
import com.connectify.connectify.model.User;
import com.connectify.connectify.service.UserService;
import com.connectify.connectify.service.JwtService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    // Signup API
    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(
            @RequestBody SignupRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userService.registerUser(user);

        String token = jwtService.generateToken(
            savedUser.getEmail()
        );

        SignupResponse response = new SignupResponse(
            savedUser.getId(),
            savedUser.getUsername(),
            savedUser.getEmail(),
            "Registration successful",
            token
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {

        User user;

        try {
            user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
            );

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse(
                        null,
                        null,
                        null,
                        "Invalid email or password",
                        null
                    ));
        }

        String token = jwtService.generateToken(
            user.getEmail()
        );

        LoginResponse response = new LoginResponse(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            "Login successful",
            token
        );

        return ResponseEntity.ok(response);
    }
}