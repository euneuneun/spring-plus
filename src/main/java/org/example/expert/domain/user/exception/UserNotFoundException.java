package org.example.expert.domain.user.exception;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException() {
		super("user not found");
	}
}
