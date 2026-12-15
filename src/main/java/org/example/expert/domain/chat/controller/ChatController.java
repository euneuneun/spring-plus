package org.example.expert.domain.chat.controller;

import org.example.expert.domain.chat.dto.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

	// 속성
	// 실제 메세지를 보낼 때 사용한다.
	private final SimpMessagingTemplate messagingTemplate;

	// 생성자
	public ChatController(SimpMessagingTemplate messagingTemplate) {
		this.messagingTemplate = messagingTemplate;
	}

	// 기능
	@MessageMapping("/chat.send")
	public void send(
		ChatMessage message,
		SimpMessageHeaderAccessor headerAccessor // 누가 보냈는지 값 확인
	) {
		String sessionId = headerAccessor.getSessionId();
		System.out.println("서버 수신 메세지");
		System.out.println("sessionId = " + sessionId);
		System.out.println("content = " + message.getContent());

		messagingTemplate.convertAndSend("/sub/chat", message);
	}

}
