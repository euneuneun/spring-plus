package org.example.expert.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	@Override
	public void configureMessageBroker(MessageBrokerRegistry registry) {
		// 메세지를 받을 거다. uri는 마음대로 설정해줘도 됨 // 채팅방 들어갈 떄 꼭 이 url 쓸 것
		registry.enableSimpleBroker("/sub");
		// 메세지를 보낼 거다. uri는 마음대로 설정해줘도 됨
		registry.setApplicationDestinationPrefixes("/pub");
	}

	// 이 경로로 들어오면 stomp에 연결 통로를 열어주는 것
	@Override
	public void registerStompEndpoints(StompEndpointRegistry registry) {
		registry.addEndpoint("/ws")
			.setAllowedOriginPatterns("*");
	}

}
