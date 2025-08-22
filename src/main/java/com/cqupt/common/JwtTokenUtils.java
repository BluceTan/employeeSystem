package com.cqupt.common;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class JwtTokenUtils {

    Instant now = Instant.now();
    Instant expiration = now.plus(2, ChronoUnit.HOURS);
    Date expirationDate = Date.from(expiration);

    /**
     * 生成token
     */
    public String genToken(Integer userId, String password) {
        return JWT.create().withAudience(String.valueOf(userId)) // 将 userId 保存到 token 里面,作为载荷
                .withExpiresAt(expirationDate) // 2小时后token过期
                .sign(Algorithm.HMAC256(password)); // 以 password 作为 token 的密钥
    }


}