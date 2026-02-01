package io.security.support.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Slf4j
@Component
public class JwtRefreshTokenProvider {

    private final Key key;
    private final long refreshTokenValidityInSeconds;

    public JwtRefreshTokenProvider(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.refresh-token-validity-in-seconds:1209600}") long refreshTokenValidityInSeconds
    ) {
        this.key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
        this.refreshTokenValidityInSeconds = refreshTokenValidityInSeconds;
    }

    public String createRefreshToken(long memberId) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + refreshTokenValidityInSeconds);

        return Jwts.builder()
                .setSubject(String.valueOf(memberId))
                .claim("type", "refresh_token")
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validate(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.warn("Refresh token expired: {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.warn("Refresh token unsupported: {}", e.getMessage());
        } catch (MalformedJwtException e) {
            log.warn("Refresh token malformed: {}", e.getMessage());
        } catch (SignatureException e) {
            log.warn("Refresh token signature invalid: {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("Refresh token is null or empty");
        }

        return false;
    }

    public Long getMemberId(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        Object type = claims.get("type");
        if(type == null && !"refresh".equals(String.valueOf(type))){
            throw new IllegalArgumentException("Invalid token type (not refresh)");
        }

        return Long.valueOf(claims.getSubject());
    }

    public long getRefreshTokenValidityInSeconds() {
        return refreshTokenValidityInSeconds;
    }

}
