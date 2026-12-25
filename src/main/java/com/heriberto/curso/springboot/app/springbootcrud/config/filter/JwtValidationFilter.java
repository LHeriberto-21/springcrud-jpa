package com.heriberto.curso.springboot.app.springbootcrud.config.filter;

import com.heriberto.curso.springboot.app.springbootcrud.config.SimpleGrantedAuthorityJsonCreator;
import com.heriberto.curso.springboot.app.springbootcrud.config.TokenJwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.util.*;

public class JwtValidationFilter extends BasicAuthenticationFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtValidationFilter.class);

    public JwtValidationFilter(AuthenticationManager authenticationManager) {
        super(authenticationManager);
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain chain) throws IOException, ServletException {

        String header = request.getHeader(TokenJwtConfig.getHeaderAuthorization());

        if (header == null || !header.startsWith(TokenJwtConfig.getPrefixToken())) {
            chain.doFilter(request, response);
            return;
        }

        try {
            Claims claims = TokenJwtConfig.getPayload(header);
            String username = claims.getSubject();
            Object authorities = claims.get("authorities");

            JsonMapper mapper = JsonMapper.builder()
                    .addMixIn(SimpleGrantedAuthority.class, SimpleGrantedAuthorityJsonCreator.class).build();

            byte[] json = mapper.writeValueAsBytes(authorities);

            Collection<? extends GrantedAuthority> auths = Arrays.asList(
                    mapper.readValue(json, SimpleGrantedAuthority[].class));

            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(username, null, auths);

            SecurityContextHolder.getContext().setAuthentication(authenticationToken);

            chain.doFilter(request, response);

        } catch (JwtException | IllegalArgumentException e) {
            Map<String, Object> json = new HashMap<>();
            json.put("error", e.getMessage());
            json.put("message", "JWT no válido");
            response.getWriter().write(new ObjectMapper().writeValueAsString(json));
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "token invalido");
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType(TokenJwtConfig.getContentType());
            logger.info(e.getMessage(), e.getCause());
            throw new RuntimeException(e);
        }


    }
}
