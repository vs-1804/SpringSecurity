package com.example.demo.service;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.TokenDto;
import com.example.demo.entity.User;
import com.example.demo.util.JWTService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService  {
	
	
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

  	
public TokenDto login(LoginDto loginDto) {
		
		try {
		
		Authentication authentication= authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.loginId(),loginDto.password()));
		
		User user =(User) authentication.getPrincipal();
		
		final String token= jwtService.generateToken(user);
		
		return new TokenDto(token, null);
		
		}
		catch ( AuthenticationException e) {
			throw new RuntimeException("Invalid Username or Password");
		}
		
      }
}
