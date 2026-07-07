package com.attendance.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import java.util.List;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class SecurityConfig {
	
	private final JwtAuthenticationFilter jwtFilter;
	
	public SecurityConfig(
	        JwtAuthenticationFilter jwtFilter) {

	    this.jwtFilter = jwtFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(
	        HttpSecurity http)
	        throws Exception {
		
		System.out.println("Security Config Loaded");

		http
	    .cors(cors -> {})
	    .csrf(csrf -> csrf.disable())

	        .authorizeHttpRequests(auth -> auth
	        	    .requestMatchers(
	        	        "/api/students/register",
	        	        "/api/students/login",
	        	        "/api/teachers/login",
	        	        "/api/password/**",
	        	        "/api/teachers/send-defaulter-mails/**",
	        	        "/api/teachers/register",
	        	        "/api/teachers/dashboard/**",
	        	        "/api/otp/**"
	        	    ).permitAll()

	        	    .requestMatchers("/api/teachers/**")
	        	    .hasAnyRole("SUPER_ADMIN","TEACHER")

	        	    .requestMatchers("/api/students/**")
	        	    .hasRole("STUDENT")

	        	    .requestMatchers("/api/attendance/**")
	        	    .permitAll()

	        	    .anyRequest()
	        	    .authenticated()
	        	);
	    http.addFilterBefore(
	            jwtFilter,
	            UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration configuration =
	            new CorsConfiguration();

	    configuration.setAllowedOrigins(
	    	    List.of(
	    	        "http://localhost:5173",
	    	        "http://192.168.29.110:5173"
	    	    )
	    	);

	    configuration.setAllowedMethods(
	            List.of(
	                    "GET",
	                    "POST",
	                    "PUT",
	                    "DELETE",
	                    "OPTIONS"
	            ));

	    configuration.setAllowedHeaders(
	            List.of("*"));

	    configuration.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();

	    source.registerCorsConfiguration(
	            "/**",
	            configuration);

	    return source;
	}
		
}