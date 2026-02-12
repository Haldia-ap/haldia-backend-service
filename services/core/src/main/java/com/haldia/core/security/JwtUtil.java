package com.haldia.core.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.Date;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

@Component
public class JwtUtil {
  @Value("${jwt.secret}")
  private String SECRET; // store in env or config
  private final long EXPIRATION = 1000 * 60 * 60*24*90L; // 1 hour

// Generate JWT token
public String generateToken(UserDetails userDetails) {
  String authorities =
      userDetails.getAuthorities().stream()
                   .map(GrantedAuthority::getAuthority)
                   .collect(Collectors.joining(","));
  return Jwts.builder()
             .setSubject(userDetails.getUsername())
              .claim("role",authorities)
             .setIssuedAt(new Date(System.currentTimeMillis()))
             .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
             .signWith(SignatureAlgorithm.HS256, SECRET)
             .compact();
}

// Extract username from token
public String extractUsername(String token) {
  return getClaims(token).getSubject();
}

// Validate token
public boolean validateToken(String token, UserDetails userDetails) {
  String username = extractUsername(token);
  return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
}

// Check if token is expired
private boolean isTokenExpired(String token) {
  return getClaims(token).getExpiration().before(new Date());
}

// Parse claims from token
private Claims getClaims(String token) {
  return Jwts.parser()
             .setSigningKey(SECRET)
             .parseClaimsJws(token)
             .getBody();
}
}