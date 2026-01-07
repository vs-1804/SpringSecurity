package com.example.demo.dto;

import com.example.demo.Enum.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	
	    private String userName;

	    private String password;

	    private Role role;
	    
	    private String firstName;
	   
	    private String lastName;

	    
}
