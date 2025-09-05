package com.ahmed.to_do_app.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

	private final String secret = "mySecretKeyThatMustBeAtLeast256BitsLongForSecurity";

	private SecretKey getKey(){
		return Keys.hmacShaKeyFor(secret.getBytes());
	}

	public String generateToken(String username){
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 86400000))
				.signWith(getKey())
				.compact();
	}

	public String extractUsername(String token) {
		try {
			return Jwts.parser()
					.verifyWith(getKey())
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getSubject();
		} catch (Exception e) {
			System.out.println("Error extracting username: " + e.getMessage());
			return null;
		}
	}

	public boolean isTokenValid(String token){
		try {
			Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token);
			System.out.println("Token validation successful!");
			return true;
		} catch (Exception e) {
			System.out.println("Token validation failed: " + e.getMessage());
			return false;
		}
	}
}
