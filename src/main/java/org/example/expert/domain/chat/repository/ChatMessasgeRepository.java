package org.example.expert.domain.chat.repository;

import java.util.List;

import org.example.expert.domain.chat.entity.ChatMessage;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ChatMessasgeRepository extends JpaRepository<ChatMessage, Long> {

	@Query("""
		select m
		from ChatMessage m
		join fetch m.sender
		where m.chatRoom.id = :roomId
		order by m.id desc
		""")
	List<ChatMessage> findRecentMessage(Long roomId, Pageable pageable);

	@Query("""
		select m
		from ChatMessage m
		join fetch m.sender
		where m.id < :lastMessageId and m.chatRoom.id = :roomId
		order by m.id desc
		""")
	List<ChatMessage> findMessageBefore(
		Long roomId,
		Long lastMessageId,
		Pageable pageable);

}
