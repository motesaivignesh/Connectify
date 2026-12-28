package com.connectify.connectify.dto;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public class UserResponse {

    private String id;
    private String username;
    private String email;
    private String bio;
    private String avatar;
}