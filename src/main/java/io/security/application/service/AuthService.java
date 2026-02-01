package io.security.application.service;

import io.security.domain.model.Member;
import io.security.interfaces.dto.TokenResponse;
import io.security.support.jwt.JwtAccessTokenProvider;
import io.security.support.jwt.JwtRefreshTokenProvider;
import io.security.support.jwt.RedisRefreshTokenStore;
import io.security.support.jwt.RefreshTokenStore;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final MemberService memberService;
    private final JwtAccessTokenProvider jwtAccessTokenProvider;
    private final RedisRefreshTokenStore refreshTokenStore;
    private final JwtRefreshTokenProvider jwtRefreshTokenProvider;

    @Transactional(readOnly = true)
    public TokenResponse login(String email, String password) {
        Member findMember = memberService.login(email, password);

        String accessToken = jwtAccessTokenProvider.createAccessToken(findMember);
        String refreshToken = jwtRefreshTokenProvider.createRefreshToken(findMember.getId());

        refreshTokenStore.save(
                findMember.getId(),
                refreshToken,
                jwtRefreshTokenProvider.getRefreshTokenValidityInSeconds()
        );

        return new TokenResponse(accessToken, refreshToken);
    }

    @Transactional(readOnly = true)
    public TokenResponse refresh(String refreshToken) {
        if (!jwtRefreshTokenProvider.validate(refreshToken)) {
            throw new IllegalArgumentException("Invalid refresh token");
        }

        Long memberId = jwtRefreshTokenProvider.getMemberId(refreshToken);

        if(!refreshTokenStore.matches(memberId, refreshToken)){
            throw new IllegalArgumentException("Invalid refresh token");
        }

        Member member = memberService.findById(memberId);
        String newAccessToken = jwtAccessTokenProvider.createAccessToken(member);

        String newRefreshToken = jwtRefreshTokenProvider.createRefreshToken(memberId);
        refreshTokenStore.save(
                memberId,
                refreshToken,
                jwtRefreshTokenProvider.getRefreshTokenValidityInSeconds()
        );

        return new TokenResponse(newAccessToken, newRefreshToken);
    }

    @Transactional
    public void logout(String refreshToken) {
        if(!jwtRefreshTokenProvider.validate(refreshToken)){
            // 이미 만료/깨짐이어도 서버 저장값 지울 수 없으니 그냥 실패 처리
            throw new IllegalArgumentException("Invalid refresh token");
        }

        Long memberId = jwtRefreshTokenProvider.getMemberId(refreshToken);
        refreshTokenStore.delete(memberId);
    }

}
