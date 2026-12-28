package com.connectify.connectify.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.connectify.connectify.model.User;
import com.connectify.connectify.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException(
                "Email already registered"
            );
        }
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException(
                "Username already taken"
            );
        }
        user.setId(null);
        user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );
        return userRepository.save(user);
    }
    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Invalid email or password"
                )
            );
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException(
                "Invalid email or password"
            );
        }
        return user;
    }
    public User getUserByEmail(String email) {

    return userRepository.findByEmail(email)
            .orElseThrow(() ->
                new IllegalArgumentException("User not found")
            );
}
}