package org.example.expert.domain.chat.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ChatRoom {

	// 속성
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	private LocalDateTime cratedAt;

	// 생성자
	protected ChatRoom() {

	}

	public ChatRoom(String name) {
		this.name = name;
		this.cratedAt = LocalDateTime.now();
	}

	// 기능
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public LocalDateTime getCratedAt() {
		return cratedAt;
	}
}
