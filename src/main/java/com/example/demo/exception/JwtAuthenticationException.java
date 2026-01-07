package com.example.demo.exception;

public class JwtAuthenticationException extends RuntimeException{
	
	private static final long serialVersionUID = 4282336515173773120L;

	public JwtAuthenticationException (String message) {
		super(message);
	}
	
	public JwtAuthenticationException (String message, Throwable cause) {
		super(message, cause);
	}

}
