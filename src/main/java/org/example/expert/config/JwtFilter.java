package org.example.expert.config;

import java.io.IOException;

import org.example.expert.domain.user.enums.UserRole;
import org.springframework.stereotype.Component;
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

@Component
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

		String requestURL = request.getRequestURI();

		if (requestURL.startsWith("/auth") || requestURL.startsWith("/ws")) {
			filterChain.doFilter(request, response);
			return;
		}

		try {
			// 토큰 있는지 없는지 검사
			String authorizationHeader = request.getHeader("Authorization");

			if (authorizationHeader == null || authorizationHeader.isBlank()) {
				log.info("JWT 토큰이 필요합니다.");
				response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "JWT 토큰이 필요 합니다.");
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
			UserRole userRole = UserRole.valueOf(claims.get("userRole", String.class));
			request.setAttribute("userId", Long.parseLong(claims.getSubject()));
			request.setAttribute("email", claims.get("email"));
			request.setAttribute("userRole", claims.get("userRole"));

			if (requestURL.startsWith("/admin")) {
				// 관리자 권한이 없는 경우 403 반환
				if (!UserRole.ADMIN.equals(userRole)) {
					response.sendError(HttpServletResponse.SC_FORBIDDEN, "관리자 권한이 없습니다.");
					return;
				}
				filterChain.doFilter(request, response);
				return;
			}
			filterChain.doFilter(request, response);
		} catch (SecurityException | MalformedJwtException e) {
			log.error("Invalid JWT signature, 유효하지 않는 JWT 서명 입니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "유효하지 않는 JWT 서명입니다.");
		} catch (ExpiredJwtException e) {
			log.error("Expired JWT token, 만료된 JWT token 입니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "만료된 JWT 토큰입니다.");
		} catch (UnsupportedJwtException e) {
			log.error("Unsupported JWT token, 지원되지 않는 JWT 토큰 입니다.", e);
			response.sendError(HttpServletResponse.SC_BAD_REQUEST, "지원되지 않는 JWT 토큰입니다.");
		} catch (Exception e) {
			log.error("Internal server error", e);
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
		}
	}
}
