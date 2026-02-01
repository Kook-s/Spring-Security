package io.security.interfaces.dto;

import lombok.Getter;

@Getter
public class LoginResponse {
    String accessToken;

    public LoginResponse(String accessToken) {
        this.accessToken = accessToken;
    }
}
