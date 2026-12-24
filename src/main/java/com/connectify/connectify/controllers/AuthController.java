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
import com.connectify.connectify.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @PostMapping("/signup")
    public ResponseEntity<SignupResponse> signup(
            @RequestBody SignupRequest request) {

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userService.registerUser(user);

        SignupResponse response = new SignupResponse(
            savedUser.getId(),
            savedUser.getUsername(),
            savedUser.getEmail(),
            "Registration successful"
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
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
                null, null, null,
                "Invalid email or password"
            ));
    }

    LoginResponse response = new LoginResponse(
        user.getId(),
        user.getUsername(),
        user.getEmail(),
        "Login successful"
    );

    return ResponseEntity.ok(response);
}
}