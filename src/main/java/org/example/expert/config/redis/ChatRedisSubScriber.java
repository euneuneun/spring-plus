package org.example.expert.config.redis;

import java.io.IOException;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.lang.Nullable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

// 구독자들이 어떻게 동작하게 할 건지
@Slf4j
@Component
public class ChatRedisSubScriber implements MessageListener {

	// 속성
	// websocket(STOMP)으로 메시지 보내는 도구
	private final SimpMessagingTemplate messagingTemplate;
	// json <-> 자바 객체 변환기
	private final ObjectMapper objectMapper;

	// 생성자
	public ChatRedisSubScriber(SimpMessagingTemplate messagingTemplate, ObjectMapper objectMapper) {
		this.messagingTemplate = messagingTemplate;
		this.objectMapper = objectMapper;
	}

	// 기능

	/**
	 * Callback for processing received objects through Redis.
	 * <li>Redis를 통해 받은 객체를 처리하는 콜백
	 *
	 * <li>구독한 채널에서 메시지를 받아서 어떻게 처리할 것인지
	 *
	 * @param message message must not be {@literal null}.
	 * @param pattern pattern matching the channel (if specified) - can be {@literal null}.
	 */
	@Override
	public void onMessage(Message message, @Nullable byte[] pattern) {

		RedisChatMessage redisChatMessage;

		// 외부에서 받은 Redis 메시지를 Spring boot가 이해할 수 있는 메시지로 변환하는 과정
		try {
			redisChatMessage = objectMapper.readValue(
				message.getBody(), // redis에서 받은 메시지 내용 ex) {"roomId":1,"senderId":3,"senderName":"이름","content":"안녕"}가 byte 형태로 들어가 있음
				RedisChatMessage.class // 이 클래스 모양으로 만들어 달라는 설계도
			); // 결과 -> json의 roomId:1은 객체의 roomId 필드로, "content" : "안녕"은 content 필드로, 이름이 같은 것끼리 값이 채워진 redischtmessage 객체가 나온다.
				// json -> 자바 객체로 바꾸는 것 -> 역직력화
		} catch (IOException e) {
			log.error("Redis 메시지 역직렬화 실패: {},", new String(message.getBody()), e);
			return;
		}

		// redis로부터 메시지를 받아 왔으면 받은 메시지를 사용자에게 보내줘야 한다. STOMP
		messagingTemplate.convertAndSend(
			"/sub/chat/" + redisChatMessage.getRoomId(),
			redisChatMessage);

	}
}
