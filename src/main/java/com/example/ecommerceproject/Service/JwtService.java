package com.example.ecommerceproject.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {
    private final String SECRET_KEY = "mysecretkeymysecretkeymysecretkeymysecretkeymysecretkeymysecretkey";

    public String generateToken(String username) {
        Date now = new Date();
        Date expiry =  new Date(now.getTime() + 1000 * 60 * 10);

        String token = Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(SignatureAlgorithm.HS256,SECRET_KEY)
                .compact();
        System.out.println("Generated token in the console : " + token);
        return token;
    }
}
