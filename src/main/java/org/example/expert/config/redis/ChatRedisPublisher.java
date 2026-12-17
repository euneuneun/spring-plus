package org.example.expert.config.redis;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

/**
 * 채팅 메시지를 Redis 채널로 발행(publish)한다.
 *
 * <p>여러 서버 인스턴스가 같은 Redis 채널을 구독하므로, 어느 서버에서 발행하든
 * 모든 서버의 {@link ChatRedisSubScriber}가 메시지를 받아 WebSocket 구독자에게 전달한다.
 *
 * @see RedisSubScriberConfig
 * @see ChatRedisSubScriber
 */
@Component
public class ChatRedisPublisher {

	// 속성
	private final RedisTemplate<String, Object> redisTemplate;

	// 생성자
	public ChatRedisPublisher(RedisTemplate<String, Object> redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	// 기능

	/**
	 * 채팅방 채널({@code chat:room:{roomId}})로 메시지를 발행한다.
	 *
	 * <p>메시지는 {@link RedisConfig}에 설정된 value serializer(JSON)로 직렬화되어 전송된다.
	 *
	 * @param roomId  메시지를 보낼 채팅방 ID
	 * @param message 발행할 채팅 메시지
	 */
	public void publish(Long roomId, RedisChatMessage message) {
		String topic = "chat:room:" + roomId;
		redisTemplate.convertAndSend(topic, message);
	}

}
