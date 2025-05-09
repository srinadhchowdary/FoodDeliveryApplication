package com.example.foodiesapi.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component // This tells Spring to treat this class as a Spring-managed component (like a utility bean)
public class JwtUtil {

    // Load the secret key from application.properties file
    @Value("${jwt.secret.key}")
    private String SECRET_KEY;

    /**
     * Generates a JWT token for the authenticated user.
     * @param userDetails contains the username and other info of the user.
     */
    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>(); // No custom claims for now
        return createToken(claims, userDetails.getUsername());
    }

    /**
     * Creates the JWT token with claims, subject, expiration and signature.
     */

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims) // extra data (we're passing empty map here)
                .setSubject(subject) // typically the username
                .setIssuedAt(new Date(System.currentTimeMillis())) // when token was created
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 hours expiry
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY) // Sign the token with secret key
                .compact(); // Build and return token as a string
    }


}
