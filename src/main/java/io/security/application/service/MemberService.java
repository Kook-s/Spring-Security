package io.security.application.service;

import io.security.application.dto.LoginResult;
import io.security.domain.model.Member;
import io.security.domain.repository.MemberRepository;
import io.security.support.jwt.JwtAccessTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtAccessTokenProvider jwtAccessTokenProvider;

    public Member findById(Long memberId){
        return memberRepository.findById(memberId);
    }

    @Transactional(readOnly = true)
    public Member login(String email, String password){
        Member findMember = memberRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Member not found with email : " + email));

        if(!passwordEncoder.matches(password, findMember.getPassword())){
            throw new IllegalArgumentException("Invalid Password!");
        }

        return findMember;
    }

    @Transactional
    public Long signup(String email, String username, String password, LocalDateTime birth){
        memberRepository.findByEmail(email).ifPresent(m -> {
            throw new IllegalArgumentException("이미 존재하는 회원입니다.");
        });

        String encodedPassword = passwordEncoder.encode(password);

        Member member = Member.create(username, email, encodedPassword, birth);
        memberRepository.save(member);

        return member.getId();
    }

}
