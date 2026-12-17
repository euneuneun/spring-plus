package org.example.expert.domain.common.interceptor;

import org.example.expert.config.JwtUtil;
import org.example.expert.domain.user.entity.User;
import org.example.expert.domain.user.exception.UserNotFoundException;
import org.example.expert.domain.user.repository.UserRepository;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Component;

@Component
public class StompAuthInterceptor implements ChannelInterceptor {

	// 속성
	private final JwtUtil jwtUtil;
	private final UserRepository userRepository;

	// 생성자
	public StompAuthInterceptor(JwtUtil jwtUtil, UserRepository userRepository) {
		this.jwtUtil = jwtUtil;
		this.userRepository = userRepository;
	}

	// 기능

	/**
	 * 메시지가 채널로 보내지기 직전에 호출되는 메서드. 들어오는 메시지를 검사하거나 바꾸거나 막을 수 있다.
	 *
	 * <p> 어떤 사용자가 websocket 연결을 했는지 검증, 연결의 소유자가 누구인지 jwt 토큰의 정보를 꺼내와서 확인 후 소유자 저장
	 *
	 * @param message 지금 지나가려는 메시지. 헤더(STOMP 명령, Authorization 등)와 payload(본문)로 이루어져 있음
	 * @param channel 메시지가 들어갈 채널. clientInboundChannel에 등록했다면 클라이언트 -> 서버 방향 채널
	 * @return Message<?> <- 실제로 채널에 보낼 메시지
	 */
	@Override
	public Message<?> preSend(Message<?> message, MessageChannel channel) {

		// (꺼낸 결과를 담는 변수) = (메시지에 붙어 있는 헤더 접근 도구를 꺼내는 static 메서드).(꺼낼 메시지, STOMP 전용 accessor로 꺼내달라는 타입 지정)
		StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

		// STOMP 명령을 모아둔 enum 중 connected 값 = StompCommand) getHeader(COMMAND_HEADER);
		if (StompCommand.CONNECT.equals(accessor.getCommand())) {

			// Bearer -> "" 변경
			String token = accessor.getFirstNativeHeader("Authorization")
				.replace("Bearer ", "");

			Long userId = Long.parseLong(jwtUtil.extractClaims(token).getSubject());

			User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException());

			// 사용자를 연결 맺은 세션에 등록
			accessor.setUser(new AuthenticatedUser(user));
		}
		return message;
	}

}
