package com.jspider.insurance_policy_management.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class PolicySecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth

	            // ✅ Swagger पूर्ण access
	            .requestMatchers(
	                "/swagger-ui/**",
	                "/swagger-ui.html",
	                "/v3/api-docs/**",
	                "/v2/api-docs/**",
	                "/swagger-resources/**",
	                "/webjars/**"
	            ).permitAll()

	            // your APIs
	            .requestMatchers("/auth/**").permitAll()
	            .requestMatchers("/admin/**").hasRole("ADMIN")
	            .requestMatchers("/agent/**").hasAnyRole("AGENT", "ADMIN")
	            .requestMatchers("/customer/**").hasRole("CUSTOMER")

	            .anyRequest().authenticated()
	        );

	    return http.build();
	}
	
	@Bean  
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	} 

}
