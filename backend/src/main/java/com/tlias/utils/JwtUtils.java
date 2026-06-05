package com.tlias.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT工具类，用于生成和解析JWT令牌
 */
public class JwtUtils {

    // 令牌过期时间：1小时（单位：毫秒）
    private static final long EXPIRATION_TIME = 3600 * 1000;
    
    // 签名密钥（实际应用中应使用更安全的密钥管理方式）
    private static final String SECRET_KEY = "aXRoZWltYQ==";

    /**
     * 生成JWT令牌
     * @param claims 要包含在令牌中的自定义数据
     * @return 生成的JWT令牌字符串
     */
    public static String generateToken(Map<String, Object> claims) {
        // 计算过期时间
        Date expirationDate = new Date(System.currentTimeMillis() + EXPIRATION_TIME);
        
        // 构建并返回JWT令牌
        return Jwts.builder()
                .setClaims(claims)  // 设置自定义数据
                .setExpiration(expirationDate)  // 设置过期时间
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)  // 设置签名算法和密钥
                .compact();
    }

    /**
     * 解析JWT令牌
     * @param token 要解析的JWT令牌字符串
     * @return 令牌中包含的自定义数据
     */
    public static Claims parseToken(String token) {
        // 解析令牌并返回其中的自定义数据
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)  // 设置签名密钥
                .parseClaimsJws(token)  // 解析令牌
                .getBody();  // 获取payload中的自定义数据
    }
}
    