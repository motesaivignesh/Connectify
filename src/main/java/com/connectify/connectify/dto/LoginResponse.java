package com.connectify.connectify.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private String id;
    private String username;
    private String email;
    private String message;
    private String token;
}