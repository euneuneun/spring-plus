package org.example.expert.domain.chat.service;

import org.example.expert.domain.chat.dto.request.ChatRoomSaveRequest;
import org.example.expert.domain.chat.dto.response.ChatRoomCreateResponse;
import org.example.expert.domain.chat.entity.ChatRoom;
import org.example.expert.domain.chat.repository.ChatRoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ChatRoomService {

	// 속성
	private final ChatRoomRepository chatRoomRepository;

	// 생성자
	public ChatRoomService(ChatRoomRepository chatRoomRepository) {
		this.chatRoomRepository = chatRoomRepository;
	}

	// 기능
	@Transactional
	public ChatRoomCreateResponse createChatRoom(ChatRoomSaveRequest request) {

		ChatRoom chatRoom = new ChatRoom(request.getName());

		ChatRoom chatRoomSave = chatRoomRepository.save(chatRoom);

		ChatRoomCreateResponse response = new ChatRoomCreateResponse(chatRoomSave.getName(),
			chatRoomSave.getCratedAt());

		return response;

	}

}
