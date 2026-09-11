package org.arihans.ecom.service;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.expiry:86400000}")
    private long expiry;


    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Long customerId, String email){
        Date now = new Date();
        Date expirySec = new Date(now.getTime() + expiry);

        return Jwts.builder()
                .subject(email)
                .claim("customerId", customerId)
                .issuedAt(now)
                .expiration(expirySec)
                .signWith(getSecretKey())
                .compact();


    }

    public Claims extractClaims(String token){
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Long extractUserName(String token){
        return extractClaims(token).get("customerId",Long.class);
    }

    public String extractEmail(String token){
        return extractClaims(token).getSubject();
    }

    public boolean isTokenValid(String token){
        try{
            extractClaims(token);
            return true;
        }
        catch(Exception e){
            return false;
        }
    }






}
