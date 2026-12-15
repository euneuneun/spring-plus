package org.example.expert.domain.chat.dto;

public class ChatMessage {

	// 속성
	private String sender;
	private String content;

	// 생성자
	public ChatMessage(String sender, String content) {
		this.sender = sender;
		this.content = content;
	}

	// 기능
	public String getSender() {
		return sender;
	}

	public String getContent() {
		return content;
	}
}
