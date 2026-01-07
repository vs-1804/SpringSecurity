package com.example.demo.filter;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.example.demo.exception.JwtAuthenticationException;
import com.example.demo.service.UserService;
import com.example.demo.util.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	private final JWTService jwtService;
	private final UserService userService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		final String authtoken = request.getHeader("Authorization");
		
		if(authtoken==null || !authtoken.startsWith("Bearer ")) {
			
			filterChain.doFilter(request, response);
			return;
		}
		
		try {
		
		DecodedJWT decodedJWT= jwtService.verifyToken(authtoken);
		
		String username= decodedJWT.getSubject();
		
		
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			
			UserDetails user = userService.loadUserByUsername(username);
			
			UsernamePasswordAuthenticationToken authenticationToken= 
					new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
			
			SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			
		}
		}
		catch (Exception e) {
			
			SecurityContextHolder.clearContext();
			throw new JwtAuthenticationException("Authentication Failed", e);
				
		}
		
		filterChain.doFilter(request, response);
	}

}
