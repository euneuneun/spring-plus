package org.example.expert.domain.chat.controller;

import java.util.List;

import org.example.expert.domain.chat.dto.response.ChatMessageResponse;
import org.example.expert.domain.chat.service.ChatQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatQueryController {

	private final ChatQueryService chatQueryService;

	public ChatQueryController(ChatQueryService chatQueryService) {
		this.chatQueryService = chatQueryService;
	}

	@GetMapping("/rooms/{roomId}/messages")
	public List<ChatMessageResponse> getRecentMessage(
		@PathVariable Long roomId,
		@RequestParam(defaultValue = "50") int size) {
		List<ChatMessageResponse> response = chatQueryService.getRecentMessage(roomId, size);
		return response;
	}

	@GetMapping("/rooms/{roomId}/messages/before/{chatId}")
	public List<ChatMessageResponse> getMessageBefore(
		@PathVariable Long roomId,
		@PathVariable Long chatId,
		@RequestParam(defaultValue = "50") int size) {
		List<ChatMessageResponse> response = chatQueryService.getMessageBefore(roomId, chatId, size);
		return response;
	}
}
