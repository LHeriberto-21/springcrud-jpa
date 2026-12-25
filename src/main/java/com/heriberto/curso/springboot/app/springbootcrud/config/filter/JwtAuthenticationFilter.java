package com.heriberto.curso.springboot.app.springbootcrud.config.filter;

import com.heriberto.curso.springboot.app.springbootcrud.config.TokenJwtConfig;
import com.heriberto.curso.springboot.app.springbootcrud.entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import tools.jackson.core.exc.StreamReadException;
import tools.jackson.databind.DatabindException;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

    private final AuthenticationManager authenticationManager;


    public JwtAuthenticationFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Authentication attemptAuthentication(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response) throws AuthenticationException {
        User user;
        String username;
        String password;

        try {
            user = new ObjectMapper().readValue(request.getInputStream(), User.class);
            username = user.getUsername();
            password = user.getPassword();
        } catch (StreamReadException | DatabindException | IOException e) {
            throw new RuntimeException(e);
        }

        UsernamePasswordAuthenticationToken authenticationToken = new
                UsernamePasswordAuthenticationToken(username, password);

        return authenticationManager.authenticate(authenticationToken);
    }


    @Override
    protected void successfulAuthentication(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain chain,
            @NonNull Authentication authResult) throws IOException, ServletException {

        TokenJwtConfig tokenJwtConfig = new TokenJwtConfig(authResult);

        response.addHeader(TokenJwtConfig.getHeaderAuthorization(), tokenJwtConfig.buildHeader());

        Map<String, String> json = new HashMap<>();
        json.put("token", tokenJwtConfig.getToken());
        json.put("username", tokenJwtConfig.getUsername());
        json.put("message", String.format("Hola! %s has iniciado sesión con éxito", tokenJwtConfig.getUsername()));

        response.getWriter().write(new ObjectMapper().writeValueAsString(json));
        response.setContentType(TokenJwtConfig.getContentType());
        response.setStatus(HttpStatus.OK.value());
    }

    @Override
    protected void unsuccessfulAuthentication(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull AuthenticationException failed) throws IOException, ServletException {

        Map<String, String> json = new HashMap<>();
        json.put("message", "Error en las credenciales: Username o password incorrecto");
        json.put("error", failed.getMessage());
        response.getWriter().write(new ObjectMapper().writeValueAsString(json));
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(TokenJwtConfig.getContentType());

    }
}
