package com.example.demo.services;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String SECRET;

    @Value("${jwt.access.expiration}")
    private long ACCESS_EXPIRATION;

    @Value("${jwt.refresh.expiration}")
    private long REFRESH_EXPIRATION;

   

    public String generateToken(UserInfo user) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("type", "access");
        claims.put("role", user.getRoles());

        return createToken(claims, user.getEmail(), ACCESS_EXPIRATION);
    }

   

    public String generateRefreshToken(UserInfo user) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("type", "refresh");
        claims.put("role", user.getRoles());

        return createToken(claims, user.getEmail(), REFRESH_EXPIRATION);
    }
   

    private String createToken(
            Map<String, Object> claims,
            String email,
            long expirationTime) {

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(getSignKey(), SignatureAlgorithm.HS256)
                .compact();
    }

  

    private Key getSignKey() {

        byte[] keyBytes = Decoders.BASE64.decode(SECRET);

        return Keys.hmacShaKeyFor(keyBytes);
    }

    

    public String extractUsername(String token) {

        return extractClaim(token, Claims::getSubject);
    }

 

    public Date extractExpiration(String token) {

        return extractClaim(token, Claims::getExpiration);
    }

  

    public <T> T extractClaim(
            String token,
            Function<Claims, T> resolver) {

        Claims claims = extractAllClaims(token);

        return resolver.apply(claims);
    }



    private Claims extractAllClaims(String token) {

        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .setAllowedClockSkewSeconds(60)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

   

    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }

    

    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        String username = extractUsername(token);

        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }



    public boolean validateRefreshToken(String token) {

        return !isTokenExpired(token);
    }

}