package io.security.interfaces.dto;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class MemberSignupRequest {private String username;
    private String email;
    private String password;
    private LocalDateTime birth;

}
