package org.example.expert.config.redis;

// Redis 전송용 메시지 DTO
public class RedisChatMessage {

	// 속성
	private Long roomId;
	private Long senderId;
	private String senderName;
	private String content;

	// 생성자
	// Jackson이 JSON -> 객체로 바꿀 때 빈 객체를 먼저 만들어야 해서 필요
	public RedisChatMessage() {
	}

	public RedisChatMessage(Long roomId, Long senderId, String senderName, String content) {
		this.roomId = roomId;
		this.senderId = senderId;
		this.senderName = senderName;
		this.content = content;
	}

	// 기능
	public Long getRoomId() {
		return roomId;
	}

	public Long getSenderId() {
		return senderId;
	}

	public String getSenderName() {
		return senderName;
	}

	public String getContent() {
		return content;
	}
}
