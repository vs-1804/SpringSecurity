package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.Enum.Role;
import com.example.demo.entity.User;
import com.example.demo.util.JWTService;

@SpringBootTest
class SpringSecurityApplicationTests {
	
	@Autowired
	JWTService jwtService;

	@Test
	void contextLoads() {
		
		User user = new User(null, "Vikas", null, Role.ADMIN, null, null, null);
		
		String token=jwtService.generateToken(user);
		
		System.out.println(token);
	}

}
