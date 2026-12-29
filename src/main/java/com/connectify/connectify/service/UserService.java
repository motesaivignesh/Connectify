package com.connectify.connectify.service;

import java.nio.charset.StandardCharsets;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.connectify.connectify.exception.DuplicateUserException;
import com.connectify.connectify.exception.InvalidCredentialsException;
import com.connectify.connectify.exception.InvalidRequestException;
import com.connectify.connectify.exception.ResourceNotFoundException;
import com.connectify.connectify.model.User;
import com.connectify.connectify.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user) {

        if (user.getPassword()
                .getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new InvalidRequestException(
                "Password must not exceed 72 UTF-8 bytes"
            );
        }

        if (userRepository.existsByEmail(user.getEmail())) {

            throw new DuplicateUserException(
                "Email already registered"
            );
        }

        if (userRepository.existsByUsername(user.getUsername())) {

            throw new DuplicateUserException(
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

        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new InvalidCredentialsException(
                "Invalid email or password"
            );
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new InvalidCredentialsException(
                        "Invalid email or password"
                    )
                );

        if (!passwordEncoder.matches(
                password, user.getPassword())) {

            throw new InvalidCredentialsException(
                "Invalid email or password"
            );
        }

        return user;
    }

    public User getUserByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "User not found"
                    )
                );
    }
}