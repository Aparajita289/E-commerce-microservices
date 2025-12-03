package com.userservice.UserService.security;

import com.userservice.UserService.entity.OAuth2ProviderType;
import com.userservice.UserService.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class AuthenticationUtil {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateJwtToken(User user){
        return Jwts.builder()
                .setSubject(user.getName())
                .claim("userId",user.getId().toString())
                .claim("role", user.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 10*60*1000))
                .signWith(getSecretKey())
                .compact();
    }
    public String getUsernameFromToken(String token){
        Claims claims = Jwts.parserBuilder().setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();
    }
    public OAuth2ProviderType getProviderTypeFromRegistrationId(String registrationId){
        OAuth2ProviderType providerType;
        switch (registrationId.toLowerCase()){
            case "google" -> providerType = OAuth2ProviderType.GOOGLE;
            case "github" -> providerType = OAuth2ProviderType.GITHUB;
            case "twitter" -> providerType = OAuth2ProviderType.TWITTER;
            default -> providerType = OAuth2ProviderType.EMAIL;
        }
        return providerType;
    }
}
