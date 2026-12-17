package org.example.expert.config.redis;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializer;

/**
 * 키는 찾기 쉽게 글자로, 값은 객체 구조를 담을 수 있게 json으로 저장한다.
 *
 * <p> 설정하지 않으면 기본값은 JDK 직렬화라서 키와 값이 모두 \xac\xed\x00\x05t\x00...같은 바이너리로 저장된다.
 * <p> 사람이 읽을 수 없고, 자바가 아닌 다른 프로그램은 해석하지 못한다.
 */
@Configuration
public class RedisConfig {

	// Spring server와 Redis 사이 소통할 수 있게 해주는 템플릿 (=통역가)
	@Bean
	public RedisTemplate<String, Object> RedisTemplate(RedisConnectionFactory conneectionFactory) {

		// key: string, value: object(아무 객체나 넣을 수 있음)
		RedisTemplate<String, Object> template = new RedisTemplate<>();
		// connectionFactory: spring과 Redis를 연결할 수 있게 해주는 모든 설정들이 들어가 있다.
		template.setConnectionFactory(conneectionFactory);

		// 일반 키를 문자열로 저장.
		template.setKeySerializer(RedisSerializer.string());
		// Hash 자료 구조 안의 필드 이름을 문자열로 저장
		template.setHashKeySerializer(RedisSerializer.string());

		// 값을 json으로 저장. 객체가 {"id":1,"message":"hi",...} 같은 형태로 들어가고, 꺼낼 때 다시 객체로 바꿔줌
		template.setValueSerializer(RedisSerializer.json());
		template.setHashValueSerializer(RedisSerializer.json());

		//
		template.afterPropertiesSet();
		return template;
	}
}
