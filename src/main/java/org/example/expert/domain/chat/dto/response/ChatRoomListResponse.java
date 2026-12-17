package org.example.expert.domain.chat.dto.response;

import java.time.LocalDateTime;

public class ChatRoomListResponse {

	private Long id;
	private String naem;
	private LocalDateTime createdAt;

	public ChatRoomListResponse(Long id, String naem, LocalDateTime createdAt) {
		this.id = id;
		this.naem = naem;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getNaem() {
		return naem;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
