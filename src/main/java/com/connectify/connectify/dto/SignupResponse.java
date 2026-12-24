package com.connectify.connectify.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignupResponse {
    private String id;
    private String username;
    private String email;
    private String message;
}
