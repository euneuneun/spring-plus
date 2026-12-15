package org.example.expert.domain.chat.dto.request;

import jakarta.validation.constraints.NotBlank;

public class ChatRoomSaveRequest {

	// 속성
	@NotBlank
	private String name;

	// 생성자
	protected ChatRoomSaveRequest() {
	}

	public ChatRoomSaveRequest(String name) {
		this.name = name;
	}

	// 기능
	public String getName() {
		return name;
	}
}
