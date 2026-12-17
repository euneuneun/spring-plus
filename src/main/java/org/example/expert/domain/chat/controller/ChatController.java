package org.example.expert.domain.chat.controller;

import java.security.Principal;

import org.example.expert.config.redis.ChatRedisPublisher;
import org.example.expert.config.redis.RedisChatMessage;
import org.example.expert.domain.chat.dto.request.ChatMessageRequest;
import org.example.expert.domain.chat.entity.ChatMessage;
import org.example.expert.domain.chat.entity.ChatRoom;
import org.example.expert.domain.chat.exception.ChatRoomNotFoundException;
import org.example.expert.domain.chat.repository.ChatMessasgeRepository;
import org.example.expert.domain.chat.repository.ChatRoomRepository;
import org.example.expert.domain.common.interceptor.AuthenticatedUser;
import org.example.expert.domain.user.entity.User;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import jakarta.validation.Valid;

@Controller
public class ChatController {

	// 속성
	// 실제 메세지를 보낼 때 사용한다.
	private final ChatRedisPublisher chatRedisPublisher;
	private final SimpMessagingTemplate messagingTemplate;
	private final ChatMessasgeRepository chatMessasgeRepository;
	private final ChatRoomRepository chatRoomRepository;

	// 생성자
	public ChatController(ChatRedisPublisher chatRedisPublisher, SimpMessagingTemplate messagingTemplate,
		ChatMessasgeRepository chatMessasgeRepository, ChatRoomRepository chatRoomRepository) {
		this.chatRedisPublisher = chatRedisPublisher;
		this.messagingTemplate = messagingTemplate;
		this.chatMessasgeRepository = chatMessasgeRepository;
		this.chatRoomRepository = chatRoomRepository;
	}

	// 기능
	@MessageMapping("/chat.send")
	public void send(
		@Valid ChatMessageRequest request, Principal principal) {

		User sender = AuthenticatedUser.fromPrincipal(principal);

		ChatRoom chatRoom = chatRoomRepository.findById(request.getChatRoomId())
			.orElseThrow(() -> new ChatRoomNotFoundException());

		ChatMessage message = new ChatMessage(sender, request.getContent(), chatRoom);

		chatMessasgeRepository.save(message);

		RedisChatMessage redisChatMessage = new RedisChatMessage(request.getChatRoomId(), sender.getId(),
			sender.getNickname(), request.getContent());

		chatRedisPublisher.publish(request.getChatRoomId(), redisChatMessage);
	}

}
