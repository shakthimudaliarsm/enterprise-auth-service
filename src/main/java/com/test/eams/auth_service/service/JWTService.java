package com.test.eams.auth_service.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.time.LocalDateTime;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.test.eams.auth_service.entity.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.util.*;

@Service
public class JWTService {
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration}")
	private long expiration;
	
	public String generateToken(String email, Role role) {
		return Jwts.builder()
		.subject(email)
		.claim("role", role)
		.issuedAt(new Date(System.currentTimeMillis()))
		.expiration(new Date(System.currentTimeMillis()+expiration))
		.signWith(getSigningKey())
		.compact();
	}
	
	private SecretKey getSigningKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}
	
	private Claims extractClaims(String token) {
		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
	}
	
	public String extractUserName(String token) {
		Claims claims = extractClaims(token);
		return claims.getSubject();
	}
	
	private Date extractExpiration(String token) {
		Claims claims = extractClaims(token);
		return claims.getExpiration();
	}
	
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	public boolean isTokenValid(String token, String email){
		return extractUserName(token).equalsIgnoreCase(email) && !isTokenExpired(token);
	}
	
		
}
