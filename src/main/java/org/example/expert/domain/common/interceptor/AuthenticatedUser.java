package org.example.expert.domain.common.interceptor;

import java.security.Principal;

import org.example.expert.domain.user.entity.User;

/**
 * STOMP에 최초로 접근한 사람의 정보의 객체를 만들어준다.
 *
 */
public class AuthenticatedUser implements Principal {

	// 속성
	private final User user;
	private final String name;

	// 생성자
	public AuthenticatedUser(User user) {
		this.user = user;
		this.name = user.getNickname();
	}

	// 기능

	// Principal 객체를 AuthenticatedUser로 형변환 or 타입 확정시켜주고 User 정보만 쉽게 꺼낼 수 있도록 한다.
	public static User fromPrincipal(Principal principal) {
		return ((AuthenticatedUser)principal).getUser();
	}

	public User getUser() {
		return user;
	}

	@Override
	public String getName() {
		return name;
	}
}
