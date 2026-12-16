package org.example.expert.domain.chat.controller;

import org.example.expert.domain.chat.dto.request.ChatMessageRequest;
import org.example.expert.domain.chat.entity.ChatMessage;
import org.example.expert.domain.chat.entity.ChatRoom;
import org.example.expert.domain.chat.exception.ChatRoomNotFoundException;
import org.example.expert.domain.chat.repository.ChatMessasgeRepository;
import org.example.expert.domain.chat.repository.ChatRoomRepository;
import org.example.expert.domain.user.entity.User;
import org.example.expert.domain.user.exception.UserNotFoundException;
import org.example.expert.domain.user.repository.UserRepository;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import jakarta.validation.Valid;

@Controller
public class ChatController {

	// 속성
	// 실제 메세지를 보낼 때 사용한다.
	private final SimpMessagingTemplate messagingTemplate;
	private final UserRepository userRepository;
	private final ChatMessasgeRepository chatMessasgeRepository;
	private final ChatRoomRepository chatRoomRepository;

	// 생성자
	public ChatController(SimpMessagingTemplate messagingTemplate, UserRepository userRepository,
		ChatMessasgeRepository chatMessasgeRepository, ChatRoomRepository chatRoomRepository) {
		this.messagingTemplate = messagingTemplate;
		this.userRepository = userRepository;
		this.chatMessasgeRepository = chatMessasgeRepository;
		this.chatRoomRepository = chatRoomRepository;
	}

	// 기능
	@MessageMapping("/chat.send")
	public void send(
		@Valid ChatMessageRequest request) {
		User sender = userRepository.findById(request.getSenderId())
			.orElseThrow(() -> new UserNotFoundException());

		ChatRoom chatRoom = chatRoomRepository.findById(request.getChatRoomId())
			.orElseThrow(() -> new ChatRoomNotFoundException());

		ChatMessage message = new ChatMessage(sender, request.getContent(), chatRoom);

		chatMessasgeRepository.save(message);

		// 받은 메시지를 발송 채팅방에 발송 시켜줘야 한다.
		// 외부에서 받아온 dto를 전달 시켜줄 예정
		messagingTemplate.convertAndSend("/sub/chat/" + request.getChatRoomId(), request);
	}

}
