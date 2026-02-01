package io.security.domain.model;

import io.security.support.status.Role;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class Member {
    private Long id;
    private String username;
    private String email;
    private String password;
    private LocalDateTime birth;
    private Role role;

    public Member(Long id, String username, String email, String password, LocalDateTime birth, Role role) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.birth = birth;
        this.role = Role.USER;
    }

    public static Member create(String username, String email, String password, LocalDateTime birth){
        Member member = new Member();
        member.username = username;
        member.email = email;
        member.password = password;
        member.birth = birth;
        member.role = Role.USER;

        return member;
    }
}
