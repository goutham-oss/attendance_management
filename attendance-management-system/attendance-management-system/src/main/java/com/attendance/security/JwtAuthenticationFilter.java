package com.attendance.security;

import java.io.IOException;

import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

    	String authHeader =
    	        request.getHeader("Authorization");

    	if(authHeader != null &&
    	        authHeader.startsWith("Bearer ")) {

    	    String token =
    	            authHeader.substring(7);

    	    if(jwtService.isTokenValid(token)) {

    	        String email =
    	                jwtService.extractEmail(token);

    	        String role =
    	                jwtService.extractRole(token);
    	        System.out.println(
    	                "ROLE FROM JWT = " + role);

    	        List<SimpleGrantedAuthority> authorities =
    	                List.of(
    	                        new SimpleGrantedAuthority(
    	                                "ROLE_" + role));

    	        UsernamePasswordAuthenticationToken auth =
    	                new UsernamePasswordAuthenticationToken(
    	                        email,
    	                        null,
    	                        authorities);
    	        System.out.println(
    	                auth.getAuthorities());

    	        SecurityContextHolder
    	                .getContext()
    	                .setAuthentication(auth);

    	        System.out.println(
    	                "Authenticated: " + email);
    	    }
    	}

    	filterChain.doFilter(request,response);
    }
    	
    	private final JwtService jwtService;

    	public JwtAuthenticationFilter(
    	        JwtService jwtService) {

    	    this.jwtService = jwtService;
    	}
}