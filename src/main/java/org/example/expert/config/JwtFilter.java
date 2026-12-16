package org.example.expert.config;

import java.io.IOException;
import java.util.List;

import org.example.expert.domain.common.dto.AuthUser;
import org.example.expert.domain.user.enums.UserRole;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtFilter extends OncePerRequestFilter {

	// 속성
	private final JwtUtil jwtUtil;

	// 생성자
	public JwtFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	// 기능
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
		FilterChain filterChain) throws ServletException, IOException {

		try {
			// 토큰 있는지 없는지 검사
			String authorizationHeader = request.getHeader("Authorization");

			// 토크 없는 요청은 AuthorizationFilter에서 검사
			if (authorizationHeader == null || authorizationHeader.isBlank()) {
				filterChain.doFilter(request, response);
				return;
			}

			// 토큰이 o -> 토큰이 유효한지 검사
			String jwt = authorizationHeader.substring(7);

			Claims claims = jwtUtil.extractClaims(jwt);
			if (claims == null) {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST, "잘못된 JWT 토큰입니다.");
				return;
			}

			// 토큰 유효 -> 어떤 정보를 가지고 있는지 확인
			Long userId = Long.parseLong(claims.getSubject());
			String email = claims.get("email", String.class);
			UserRole userRole = UserRole.valueOf(claims.get("userRole", String.class));

			AuthUser authUser = new AuthUser(userId, email, userRole);

			SecurityContextHolder.getContext()
				.setAuthentication(new UsernamePasswordAuthenticationToken(authUser, null,
					List.of(new SimpleGrantedAuthority("ROLE_" + userRole.name()))));

			filterChain.doFilter(request, response);
		} catch (SecurityException | MalformedJwtException e) {
			log.error("Invalid JWT signature, 유효하지 않는 JWT 서명 입니다.", e);
			response.sendError(response.SC_UNAUTHORIZED, "유효하지 않는 JWT 서명입니다.");
		} catch (ExpiredJwtException e) {
			log.error("Expired JWT token, 만료된 JWT token 입니다.", e);
			response.sendError(response.SC_UNAUTHORIZED, "만료된 JWT 토큰입니다.");
		} catch (UnsupportedJwtException e) {
			log.error("Unsupported JWT token, 지원되지 않는 JWT 토큰 입니다.", e);
			response.sendError(response.SC_BAD_REQUEST, "지원되지 않는 JWT 토큰입니다.");
		} catch (Exception e) {
			log.error("Internal server error", e);
			response.sendError(response.SC_INTERNAL_SERVER_ERROR);
		}
	}
}
