package com.tlias;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    @Test
    public void testGenerateJwt() {
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("username", "admin");
        dataMap.put("id", "1");
        String jwt =Jwts.builder().signWith(SignatureAlgorithm.HS256, "aXRoZWltYQ==").
            setClaims(dataMap).
            setExpiration(new Date(System.currentTimeMillis() + 3600*1000)).
            compact();
        System.out.println(jwt);
    }

    @Test
    public void testParseJwt() {
        String jwt ="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6IjEiLCJleHAiOjE3NTc2Nzg5MDUsInVzZXJuYW1lIjoiYWRtaW4ifQ.kNGRM-RP2OJbBisyXZU21_fVxcAfQQG_jqebegrjgAM";
        Map<String, Object> claims = Jwts.parser().
            setSigningKey("aXRoZWltYQ==").
            parseClaimsJws(jwt).
            getBody();//获取jwt中的payload自定义数据
        System.out.println(claims);
    }

}
