package org.example.expert.domain.common.exception;

public class ChatRoomNotFoundException extends RuntimeException {
	public ChatRoomNotFoundException() {
		super("chatroom not found");
	}
}
