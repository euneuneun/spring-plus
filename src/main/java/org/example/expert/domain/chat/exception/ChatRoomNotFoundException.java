package org.example.expert.domain.chat.exception;

public class ChatRoomNotFoundException extends RuntimeException {
	public ChatRoomNotFoundException() {
		super("chatroom not found");
	}
}
