package com.example.auth_api.jwt;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtRequestFilter extends OncePerRequestFilter {

    private static final String AUTH_HEADER_STARTING = "Bearer ";
    private static final String AUTH_HEADER_KEY = "Authorization";

    private final JwtTokenUtils jwtTokenUtils;

    private final UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        final String header = request.getHeader(AUTH_HEADER_KEY);

        if (header != null && header.startsWith(AUTH_HEADER_STARTING)) {

            final String jwt = header.substring(AUTH_HEADER_STARTING.length());

            try {
                final String email = jwtTokenUtils.getEmail(jwt);

                if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                    log.debug("Loading user details for user: {}", email);

                    final UserDetails userDetails = userDetailsService.loadUserByUsername(email);

                    final UsernamePasswordAuthenticationToken token =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails.getUsername(),
                                    null,
                                    userDetails.getAuthorities()
                            );

                    SecurityContextHolder.getContext().setAuthentication(token);

                    log.debug("Set authentication for user: {}", email);
                }

                filterChain.doFilter(request, response);

            } catch (ExpiredJwtException e) {
                log.warn("JWT expired: {}", e.getMessage());
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT expired");
            } catch (JwtException e) {
                log.warn("JWT invalid: {}", e.getMessage());
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT invalid");
            } catch (Exception e) {
                log.error("Security workflow error!", e);
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }

        } else {
            filterChain.doFilter(request, response);
        }
    }
}
