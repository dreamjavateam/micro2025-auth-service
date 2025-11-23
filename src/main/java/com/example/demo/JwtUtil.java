package com.example.demo;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

@Component
public class JwtUtil {

	private final SecretKey key = Keys.hmacShaKeyFor("THIS_IS_SECRET_KEY_256_BIT_MINIMUM_CHANGE_ME_123456".getBytes());

	public String generateToken(String username, List<String> roles) {

		return Jwts.builder().setSubject(username).claim("roles", roles).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 3600_000)) // 1 hour
				.signWith(key, SignatureAlgorithm.HS256).compact();
	}
}
