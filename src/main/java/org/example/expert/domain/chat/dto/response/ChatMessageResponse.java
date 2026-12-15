package org.example.expert.domain.chat.dto.response;

import java.time.LocalDateTime;

import org.example.expert.domain.chat.entity.ChatMessage;

public class ChatMessageResponse {

	// 속성
	private Long messageId;
	private String content;
	private Long senderId;
	private String senderName;
	private LocalDateTime createdAt;

	// 생성자
	public ChatMessageResponse(ChatMessage message) {
		this.messageId = message.getId();
		this.content = message.getContent();
		this.senderId = message.getSenderId().getId();
		this.senderName = message.getSenderId().getNickname();
		this.createdAt = message.getCreatedAt();
	}

	// 기능
	public Long getMessageId() {
		return messageId;
	}

	public String getContent() {
		return content;
	}

	public Long getSenderId() {
		return senderId;
	}

	public String getSenderName() {
		return senderName;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
