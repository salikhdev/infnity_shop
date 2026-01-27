package uz.salikhdev.infinity_shop.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    private final String VERIFY_KEY = "verification:";


    // VERIFICATION =======
    public void saveVerificationCode(String email, Long code) {
        redisTemplate.opsForValue().set(email, code.toString(), 3, TimeUnit.MINUTES);
    }

    public String getVerificationCode(String email) {
        return redisTemplate.opsForValue().get(VERIFY_KEY + email);
    }

    public void deleteVerificationCode(String email) {
        redisTemplate.delete(VERIFY_KEY + email);
    }

}
