package com.OnlineFood.config;

import java.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.OnlineFood.Service.CustomUserDetailsService;
 

 
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 
    @Autowired
    private JwtService jwtService;
 
    @Autowired
    private CustomUserDetailsService userDetailsService;
 
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
 
        final String authHeader = request.getHeader("Authorization");
        final String jwtToken;
        final String username;
 
        // 1. Check if header missing or not a Bearer token
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
 
        // 2. Extract JWT
        jwtToken = authHeader.substring(7);
 
        // 3. Extract username from token
        username = jwtService.extractUsername(jwtToken);
 
        // 4. Validate and authenticate user
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
 
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
 
            if (jwtService.isTokenValid(jwtToken, userDetails)) {
 
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities());
 
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
 
                // Set authentication
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
 
        // Continue filter chain
        filterChain.doFilter(request, response);
    }
}
