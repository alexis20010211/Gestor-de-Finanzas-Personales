package com.finantrack.backend.security;

import java.io.IOException;
import java.util.logging.Logger;

import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private static final Logger log = Logger.getLogger(JwtAuthFilter.class.getName());

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthFilter(JwtService jwtService,
                         UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        //  CORS preflight
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            filterChain.doFilter(request, response);
            return;
        }

        String path = request.getServletPath();

        //  Public endpoints
        if (path.startsWith("/api/auth/") || path.startsWith("/error")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");

        log.info("➡ REQUEST: " + path);
        log.info("➡ AUTH HEADER: " + authHeader);

        //  No token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            log.warning("❌ No Bearer token");
            filterChain.doFilter(request, response);
            return;
        }

        String jwt = authHeader.substring(7);

        String userEmail;

        try {
            userEmail = jwtService.extractUsername(jwt);
            log.info("➡ JWT USER: " + userEmail);
        } catch (Exception e) {
            log.warning("❌ JWT inválido o corrupto");
            filterChain.doFilter(request, response);
            return;
        }

        if (userEmail != null &&
                SecurityContextHolder.getContext().getAuthentication() == null) {

            try {
                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(userEmail);

                boolean isValid = jwtService.isTokenValid(jwt, userDetails);

                log.info("➡ TOKEN VALID: " + isValid);

                if (isValid) {

                    UsernamePasswordAuthenticationToken authToken =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    authToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    SecurityContextHolder.getContext().setAuthentication(authToken);

                    log.info("✅ AUTH SUCCESS → " + userEmail);

                } else {
                    log.warning("❌ TOKEN INVALID → " + userEmail);
                }

            } catch (Exception e) {
                log.warning(" USER NOT FOUND: " + userEmail);
            }
        }

        //  IMPORTANTE: SIEMPRE CONTINUAR
        filterChain.doFilter(request, response);
    }
}