package io.security.support.jwt;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class RedisRefreshTokenStore implements RefreshTokenStore{

    private static final String KEY_PREFIX = "refresh:";
    private final StringRedisTemplate redisTemplate;

    @Override
    public void save(Long memberId, String refreshToken, long ttlSeconds) {
        String key = KEY_PREFIX  + memberId;
        redisTemplate.opsForValue().set(key, refreshToken, ttlSeconds, TimeUnit.SECONDS);
    }

    @Override
    public boolean matches(Long memberId, String refreshToken) {
        String key = KEY_PREFIX + memberId;
        String stored = redisTemplate.opsForValue().get(key);
        return stored != null && stored.equals(refreshToken);
    }

    @Override
    public void delete(Long memberId) {
        String key = KEY_PREFIX + memberId;
        redisTemplate.delete(key);
    }
}
