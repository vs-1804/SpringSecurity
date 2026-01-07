package com.example.demo.Controller;


import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {
	
	
	
	@GetMapping("/home")
	public  String home(HttpServletRequest request) {
		
		///Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
		 
		 return "Welcome "+SecurityContextHolder.getContext().getAuthentication().getName();
	}
	
	
	
	

}
