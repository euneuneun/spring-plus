package org.example.expert.domain.chat.service;

import java.util.ArrayList;
import java.util.List;

import org.example.expert.domain.chat.dto.request.ChatRoomSaveRequest;
import org.example.expert.domain.chat.dto.response.ChatRoomCreateResponse;
import org.example.expert.domain.chat.dto.response.ChatRoomListResponse;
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

	public List<ChatRoomListResponse> getChatRoom() {

		List<ChatRoom> chatRoomList = chatRoomRepository.findAll();

		List<ChatRoomListResponse> response = new ArrayList<>();

		for (ChatRoom chatRoom : chatRoomList) {
			ChatRoomListResponse chatRoomResponse = new ChatRoomListResponse(chatRoom.getId(), chatRoom.getName(),
				chatRoom.getCratedAt());

			response.add(chatRoomResponse);
		}

		return response;

	}

}
