package com.connectify.connectify.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class SignupResponse {

    private String id;
    private String username;
    private String email;
    private String message;
    private String token;
}