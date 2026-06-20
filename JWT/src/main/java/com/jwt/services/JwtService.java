package com.jwt.services;


import java.util.Date;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {
    private final String SECRET="hello000000000000000000000000000000000000000000000000000000000";

    public String generateToken(String username) {

        return Jwts.builder().subject(username)
        .issuedAt((new Date()))
    .expiration(new Date(System.currentTimeMillis()+1000*60*60))
    .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
    .compact();
    }

   public String extractUsername(String token) {
            return Jwts.parser()
                        .verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes())) // Replaces setSigningKey in newer versions
                        .build()
                        .parseSignedClaims(token) // Replaces parseClaimsJws
                        .getPayload()
                        .getSubject();
        }


}