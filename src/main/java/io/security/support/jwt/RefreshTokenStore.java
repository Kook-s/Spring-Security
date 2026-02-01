package io.security.support.jwt;

public interface RefreshTokenStore {
    void save(Long memberId, String refreshToken, long ttlSeconds);

    boolean matches(Long memberId, String refreshToken);

    void delete(Long memberId);
}
