package io.security.interfaces.controller;

import io.security.application.service.MemberService;
import io.security.domain.model.Member;
import io.security.interfaces.dto.LoginRequest;
import io.security.interfaces.dto.LoginResponse;
import io.security.interfaces.dto.MemberSignupRequest;
import io.security.support.jwt.JwtAccessTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/{memberId}")
    public ResponseEntity<Member> findById(@PathVariable("memberId")Long memberId){
        return ResponseEntity.ok().body(memberService.findById(memberId));
    }

    @PostMapping("/signup")
    public ResponseEntity<Long> signup(@RequestBody MemberSignupRequest request){

        Long memberId = memberService.signup(
                request.getEmail(),
                request.getUsername(),
                request.getPassword(),
                request.getBirth()
        );

        return ResponseEntity.ok().body(memberId);
    }


}
