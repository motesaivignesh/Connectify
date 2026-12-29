package com.connectify.connectify.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.connectify.connectify.dto.LoginRequest;
import com.connectify.connectify.dto.LoginResponse;
import com.connectify.connectify.dto.SignupRequest;
import com.connectify.connectify.dto.SignupResponse;
import com.connectify.connectify.model.User;
import com.connectify.connectify.service.JwtService;
import com.connectify.connectify.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(
            @Valid @RequestBody SignupRequest request) {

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

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        User user = userService.loginUser(
            request.getEmail(),
            request.getPassword()
        );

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