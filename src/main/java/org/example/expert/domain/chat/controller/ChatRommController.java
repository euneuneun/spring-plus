package org.example.expert.domain.chat.controller;

import java.util.List;

import org.example.expert.domain.chat.dto.request.ChatRoomSaveRequest;
import org.example.expert.domain.chat.dto.response.ChatRoomCreateResponse;
import org.example.expert.domain.chat.dto.response.ChatRoomListResponse;
import org.example.expert.domain.chat.service.ChatRoomService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/chat/rooms")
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

	@GetMapping
	public List<ChatRoomListResponse> getChatRoom() {

		List<ChatRoomListResponse> response = chatRoomService.getChatRoom();

		return response;
	}

}
