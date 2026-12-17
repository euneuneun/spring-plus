package org.example.expert.domain.chat.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ChatMessageRequest {

	@NotNull
	@Size(min = 1)
	private String content;

	@NotNull
	private Long chatRoomId;

	// 생성자
	public ChatMessageRequest(String content, Long chatRoom) {
		this.content = content;
		this.chatRoomId = chatRoom;
	}

	// 기능
	public String getContent() {
		return content;
	}

	public Long getChatRoomId() {
		return chatRoomId;
	}
}
