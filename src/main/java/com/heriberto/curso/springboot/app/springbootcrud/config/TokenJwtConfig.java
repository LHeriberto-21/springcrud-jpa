package com.heriberto.curso.springboot.app.springbootcrud.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class TokenJwtConfig {

    @Value("${jwt.secret.key}")
    private static String JWT_SECRET_PROPERTIES;

    private static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();
    private static final String PREFIX_TOKEN = "Bearer ";
    private static final String HEADER_AUTHORIZATION = "Authorization";
    private static final String CONTENT_TYPE = "application/json";

    private final Authentication authentication;

    public TokenJwtConfig(Authentication authentication) {
        this.authentication = authentication;
    }

    public static SecretKey getSecretKey() {
        return SECRET_KEY;
    }

    public static String getPrefixToken() {
        return PREFIX_TOKEN;
    }

    public static String getHeaderAuthorization() {
        return HEADER_AUTHORIZATION;
    }

    public static String getContentType() {
        return CONTENT_TYPE;
    }

    public String buildHeader() {
        return getPrefixToken() + getToken();
    }

    public String getToken() {
        return Jwts.builder()
                .subject(authentication.getName())
                .claims(getClaims())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 3600 * 1000))
                .signWith(SECRET_KEY)
                .compact();
    }

    public String getUsername() {
        return authentication.getName();
    }

    public List<SimpleGrantedAuthority> getRoles() {
        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .filter(Objects::nonNull)
                .filter(auth -> auth.startsWith("ROLE_"))
                .map(SimpleGrantedAuthority::new)
                .toList();
    }

    public Claims getClaims() {
        return Jwts.claims()
                .add("authorities", getRoles())
                .add("username", getUsername())
                .build();
    }

    public static Claims getPayload(String bearer) {
        String token = bearer.replace(PREFIX_TOKEN, "");

        return Jwts.parser()
                .verifyWith(SECRET_KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}
