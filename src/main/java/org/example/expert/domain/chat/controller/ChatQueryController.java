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
@RequestMapping("/chat")
public class ChatQueryController {

	private final ChatQueryService chatQueryService;

	public ChatQueryController(ChatQueryService chatQueryService) {
		this.chatQueryService = chatQueryService;
	}

	@GetMapping("/messages")
	public List<ChatMessageResponse> getRecentMessage(
		@RequestParam(defaultValue = "50") int size) {
		List<ChatMessageResponse> response = chatQueryService.getRecentMessage(size);
		return response;
	}

	@GetMapping("/messages/before/{id}")
	public List<ChatMessageResponse> getMessageBefore(
		@PathVariable Long id,
		@RequestParam(defaultValue = "50") int size) {
		List<ChatMessageResponse> response = chatQueryService.getMessageBefore(id, size);
		return response;
	}
}
