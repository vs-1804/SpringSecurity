package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.demo.filter.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity(debug = false)
@RequiredArgsConstructor
public class SecurityConfig  {
	

    private final JwtAuthenticationFilter authenticationFilter;
	
	@Bean
	SecurityFilterChain securityWebFilterChain(HttpSecurity http) throws Exception {
		
		http
		.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.authorizeHttpRequests(auth-> auth
		.requestMatchers("/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**","/auth/*").permitAll()
		.requestMatchers("/user/**").hasAuthority("ADMIN")
		.anyRequest().authenticated()
		)
		.addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class)
		.csrf(csrf-> csrf.disable())
		.formLogin(login ->login.disable());
		
	    
		return http.build();
		
	}
	
	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
		
		return configuration.getAuthenticationManager();
	}
	
}



