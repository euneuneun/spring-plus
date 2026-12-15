package org.example.expert.domain.common.exception;

public class UserNotFoundException extends RuntimeException {
	public UserNotFoundException() {
		super("user not found");
	}
}
