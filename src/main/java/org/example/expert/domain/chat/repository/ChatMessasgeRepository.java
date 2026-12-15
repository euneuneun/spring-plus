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
		join fetch m.senderId
		order by m.id desc
		""")
	List<ChatMessage> findRecentMessage(Pageable pageable);
}
