package com.example.demo.service;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.repository.UserRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService implements UserDetailsService {

	
	private final UserRepository  userRepository;
    private final UserMapper mapper;
    private final PasswordEncoder passwordEncoder;
   
	@Override
	public UserDetails loadUserByUsername(String username) {
		
		if (username == null || username.trim().isEmpty()) {
	        throw new RuntimeException("Username is null or empty");
	    }
		return userRepository.findByUserName(username)
				.orElseThrow(()-> new RuntimeException("User not found"));
	}
	
	public void saveUser(UserDto dto) {
		
		boolean exist =userRepository.existsByUserName(dto.getUserName());
		if(exist) {
			throw new RuntimeException("User already exist with UserName: "+dto.getUserName());
		}
		User user= mapper.toEntity(dto);
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
		userRepository.save(user);
		
	}
	
	
	
	
	

}
