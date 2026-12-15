package org.example.expert.domain.chat.controller;

import org.example.expert.domain.chat.dto.request.ChatRoomSaveRequest;
import org.example.expert.domain.chat.dto.response.ChatRoomCreateResponse;
import org.example.expert.domain.chat.service.ChatRoomService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/chat/rooms")
public class ChatRommController {

	// 속성
	private final ChatRoomService chatRoomService;

	// 생성자
	public ChatRommController(ChatRoomService chatRoomService) {
		this.chatRoomService = chatRoomService;
	}

	// 기능
	@PostMapping
	public ChatRoomCreateResponse createChatRoom(@RequestBody @Valid ChatRoomSaveRequest request) {

		ChatRoomCreateResponse response = chatRoomService.createChatRoom(request);

		return response;
	}

}
