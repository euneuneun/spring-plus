package org.example.expert.domain.chat.entity;

import java.time.LocalDateTime;

import org.example.expert.domain.user.entity.User;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class ChatMessage {

	// 속성
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	private ChatRoom chatRoom;

	@ManyToOne(fetch = FetchType.LAZY)
	private User sender;

	@Column(nullable = false)
	private String content;

	private LocalDateTime createdAt;

	// 생성자
	protected ChatMessage() {
	}

	public ChatMessage(User sender, String content, ChatRoom chatRoom) {
		this.sender = sender;
		this.content = content;
		this.chatRoom = chatRoom;
		this.createdAt = LocalDateTime.now();
	}

	// 기능
	public Long getId() {
		return id;
	}

	public User getSender() {
		return sender;
	}

	public String getContent() {
		return content;
	}

	public ChatRoom getChatRoom() {
		return chatRoom;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
}
