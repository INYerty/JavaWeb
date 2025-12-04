package org.inyert.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT Utility Class for generating and parsing JWT tokens
 */
public class JwtUtils {

    private static final String SECRET_KEY = "546L5pm654Kc";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 12; // 12 hours

    /**
     * Generate JWT token with provided claims
     *
     * @param claims Map containing the data to be included in the token
     * @return Generated JWT token string
     */
    public static String generateJwt(Map<String, Object> claims) {
        return Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .compact();
    }

    /**
     * Parse JWT token and extract claims
     *
     * @param token JWT token string to be parsed
     * @return Claims extracted from the token
     */
    public static Claims parseJwt(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }
}


