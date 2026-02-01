package io.security.interfaces.dto;

import lombok.Getter;

@Getter
public class LoginRequest {
    private String email;
    private String password;
}
