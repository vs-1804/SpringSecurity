package com.example.demo.util;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import org.springframework.stereotype.Service;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import com.example.demo.entity.User;
import com.example.demo.exception.JwtAuthenticationException;


@Service
public class JWTService {

	private final Algorithm signingAlgorithm;
	private final JWTVerifier jwtVerifier;
	private final JWTProps  props;
	
	public JWTService(JWTProps props) {
		
		this.props=props;
		this.signingAlgorithm = Algorithm.HMAC256(
				Base64.getDecoder().decode(props.getSecret()));
		this.jwtVerifier= JWT.require(signingAlgorithm)
				  .acceptLeeway(10)
				  .build();
	}
	
	public String generateToken(User user) {
		Instant now = Instant.now();
		
      try {
		return JWT.create().withSubject(user.getUsername())
				.withClaim("roles", user.getRole().name())
				.withIssuedAt(Date.from(now))
				.withExpiresAt(Date.from(now.plusSeconds(props.getExpirationSecs())))
				.sign(signingAlgorithm);
		
      }
      catch (Exception e) {
		
    	  throw new JwtAuthenticationException("Exception in JWT Token Generation", e);
	}

	}
	
	public DecodedJWT verifyToken(String token) {
		
		if(token==null || token.isEmpty()) {
			throw new JwtAuthenticationException("Token is Empty");
		}

		try {
		
			return jwtVerifier.verify(stripBearerToken(token));


		} catch (Exception e) {
 
			throw new JwtAuthenticationException("Invalid Token", e);
			    
		}
	}
	
	 private String stripBearerToken(String token) {
		 
		 return token.startsWith("Bearer ")?token.substring(7):token;
	 }
	
	
}
