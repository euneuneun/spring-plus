package org.example.expert.domain.chat.dto.response;

import java.time.LocalDateTime;

public class ChatRoomCreateResponse {

	// 속성
	private String name;
	private LocalDateTime createdAt;

	// 생상자
	public ChatRoomCreateResponse(String name, LocalDateTime createdAt) {
		this.name = name;
		this.createdAt = createdAt;
	}

	// 기능
	public String getName() {
		return name;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
