package io.security.infra.entity;

import io.security.domain.model.Member;
import io.security.support.status.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "member")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MemberEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String password;
    private LocalDateTime birth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    public static MemberEntity from(Member member){
        return new MemberEntity(
                member.getId(),
                member.getUsername(),
                member.getEmail(),
                member.getPassword(),
                member.getBirth(),
                member.getRole()
        );
    }

    public Member toMember(){
        return new Member(id, username, email, password, birth, role);
    }


}
