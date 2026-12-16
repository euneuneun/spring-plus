package org.example.expert.domain.chat.service;

import java.util.ArrayList;
import java.util.List;

import org.example.expert.domain.chat.dto.response.ChatMessageResponse;
import org.example.expert.domain.chat.entity.ChatMessage;
import org.example.expert.domain.chat.repository.ChatMessasgeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ChatQueryService {

	// 속성
	private final ChatMessasgeRepository chatMessasgeRepository;

	// 생성자
	public ChatQueryService(ChatMessasgeRepository chatMessasgeRepository) {
		this.chatMessasgeRepository = chatMessasgeRepository;
	}

	// 기능
	public List<ChatMessageResponse> getRecentMessage(Long roomId, int size) {

		Pageable pageable = PageRequest.of(0, size);

		List<ChatMessage> chatMessageList = chatMessasgeRepository.findRecentMessage(roomId, pageable);

		List<ChatMessageResponse> chatMessageResponsesList = new ArrayList<>();

		for (ChatMessage chatMessage : chatMessageList) {

			ChatMessageResponse response = new ChatMessageResponse(chatMessage);

			chatMessageResponsesList.add(response);
		}

		return chatMessageResponsesList;
	}

	public List<ChatMessageResponse> getMessageBefore(Long roomId, Long lastMessageId, int size) {

		Pageable pageable = PageRequest.of(0, size);

		List<ChatMessage> chatMessageList = chatMessasgeRepository.findMessageBefore(roomId, lastMessageId, pageable);

		List<ChatMessageResponse> chatMessageResponseList = new ArrayList<>();

		for (ChatMessage chatMessage : chatMessageList) {

			ChatMessageResponse chatMessageResponse = new ChatMessageResponse(chatMessage);

			chatMessageResponseList.add(chatMessageResponse);
		}

		return chatMessageResponseList;
	}

}
