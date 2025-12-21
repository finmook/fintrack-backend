package com.nif.fintrack.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret:somesecret}")
    private String secret;
    @Value("${jwt.expiration:86400000}")
    private Long expiration;

    private SecretKey getSigningKey(){
        byte[] keyBytes=secret.getBytes();
        return new SecretKeySpec(keyBytes,"HmacSHA256");
    }

    public String generateToken(String email){
        Date now=new Date();
        Date expiryDate=new Date(now.getTime()+expiration);
        return Jwts.builder().subject(email).issuedAt(now).expiration(expiryDate).signWith(getSigningKey()).compact();
    }

    public String getEmailFromToken(String token){
        Claims claims = Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
        return claims.getSubject();
    }

    public boolean isTokenValid(String token){
        try{
            Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public boolean isTokenExpired(String token){
        try{
            Claims claims=Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return claims.getExpiration().before(new Date());

        }catch(Exception e){
            return true;
        }
    }


}
