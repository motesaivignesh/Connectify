package com.connectify.connectify.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.connectify.connectify.model.User;
import com.connectify.connectify.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        if (email == null || email.isBlank()) {
            throw new UsernameNotFoundException("Email cannot be blank");
        }

        String normalizedEmail = email.trim();
        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "User not found: " + normalizedEmail
                    )
                );

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new UsernameNotFoundException(
                "User account has no email"
            );
        }

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new UsernameNotFoundException(
                "User account has no password"
            );
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles("USER")
                .build();
    }
}