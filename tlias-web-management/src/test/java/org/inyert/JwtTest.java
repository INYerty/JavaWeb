package org.inyert;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {

    //生成JWT令牌
    @Test
    public void testGenerateJwt(){
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("id",1);
        dataMap.put("username","admin");
        String jwt =  Jwts.builder().signWith(SignatureAlgorithm.HS256,"546L5pm654Kc")//指定加密算法及密钥
                .addClaims(dataMap)//添加自定义信息 Map集合
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24*20))//设置过期时间 + 20 天
                .compact();//生成JWT令牌
        System.out.println(jwt);
    }

    @Test
    public void testparseJwt(){
        String token = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwidXNlcm5hbWUiOiJhZG1pbiIsImV4cCI6MTc2NjczODIwMX0.pUYYzpPoTDX1EbTj-aYRjfdtHGUOqeC86BB8m8XMRf0";
        Claims claims = Jwts.parser().setSigningKey("546L5pm654Kc")//指定密钥
                .parseClaimsJws(token)
                .getBody();//解析JWT令牌 Map集合
        System.out.println(claims);
    }

}
//io.jsonwebtoken.ExpiredJwtException: JWT expired at 2025-12-02T20:34:47Z. Current time: 2025-12-02T20:34:49Z, a difference of 2370 milliseconds.  Allowed clock skew: 0 milliseconds.