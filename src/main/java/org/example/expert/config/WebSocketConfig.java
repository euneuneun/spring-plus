package org.example.expert.config;

import org.example.expert.domain.common.interceptor.StompAuthInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

	// 속성
	private final StompAuthInterceptor stompAuthInterceptor;

	// 생성자
	public WebSocketConfig(StompAuthInterceptor stompAuthInterceptor) {
		this.stompAuthInterceptor = stompAuthInterceptor;
	}

	// 기능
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
			.setAllowedOriginPatterns("*")
			.withSockJS();
	}

	/**
	 * "클라이언트 -> 서버" 방향 채널을 설정하는 메서드
	 *
	 * <p> 클라이언트가 보내는 CONNECT, SUBSCRIBE, SEND 같은 프레임이 전부 이 채널을 지나간다.
	 *
	 * @param registration 그 채널의 설정 도구, Spring이 넘겨줌.
	 */
	@Override
	public void configureClientInboundChannel(ChannelRegistration registration) {

		// 이 채널에 인터셉터를 끼워 넣는다. 이제 메시지가 지날 때마다  StompAuthInterceptor.preSend()가 먼저 호출된다.
		registration.interceptors(stompAuthInterceptor);
	}

}
