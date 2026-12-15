package org.example.expert.domain.chat.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ChatMessageRequest {

	// 속성
	@NotNull
	private Long senderId;

	@NotNull
	@Size(min = 1)
	private String content;

	@NotNull
	private Long chatRoomId;

	// 생성자
	public ChatMessageRequest(Long senderId, String content, Long chatRoom) {
		this.senderId = senderId;
		this.content = content;
		this.chatRoomId = chatRoom;
	}

	// 기능
	public Long getSenderId() {
		return senderId;
	}

	public String getContent() {
		return content;
	}

	public Long getChatRoomId() {
		return chatRoomId;
	}
}
