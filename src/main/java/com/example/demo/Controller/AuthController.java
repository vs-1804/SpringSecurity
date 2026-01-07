package com.example.demo.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginDto;
import com.example.demo.dto.UserDto;
import com.example.demo.service.AuthService;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/auth")
@RequiredArgsConstructor
@RestController
public class AuthController {
	
	private final UserService userService;
	private final AuthService authService;
	
	
	
	@PostMapping("/login")
	public ResponseEntity<?>  login (@RequestBody LoginDto loginDto){
		
		
		return ResponseEntity.ok(authService.login(loginDto));
		
	}
	
	@PostMapping("/signup")
	public ResponseEntity<String> save(@RequestBody UserDto dto){
		
		userService.saveUser(dto);
		return ResponseEntity.ok("User Created");
	}

}
	
