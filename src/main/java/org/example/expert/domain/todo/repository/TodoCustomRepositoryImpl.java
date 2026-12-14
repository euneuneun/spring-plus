package org.example.expert.domain.todo.repository;

import static org.example.expert.domain.comment.entity.QComment.*;
import static org.example.expert.domain.manager.entity.QManager.*;
import static org.example.expert.domain.todo.entity.QTodo.*;
import static org.example.expert.domain.user.entity.QUser.*;

import java.util.List;
import java.util.Optional;

import org.example.expert.domain.todo.dto.response.TodoSearchResponse;
import org.example.expert.domain.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TodoCustomRepositoryImpl implements TodoCustomRepository {

	private final JPAQueryFactory queryFactory;

	@Override
	public Optional<Todo> findByIdWithUser(Long todoId) {
		Todo result = queryFactory
			.selectFrom(todo)
			.join(todo.user, user).fetchJoin()
			.where(todo.id.eq(todoId))
			.fetchOne();
		return Optional.ofNullable(result);
	}

	public Page<TodoSearchResponse> searchTodoPage(String keyword, String nickname, Pageable pageable) {

		BooleanBuilder builder = new BooleanBuilder();

		if (keyword != null && !keyword.isBlank()) {
			builder.and(todo.title.contains(keyword));
		}
		if (nickname != null && !nickname.isBlank()) {
			builder.and(todo.user.nickname.contains(nickname));
		}

		List<TodoSearchResponse> result = queryFactory
			.select(Projections.constructor(TodoSearchResponse.class,
				todo.title,
				JPAExpressions.select(manager.count())
					.from(manager)
					.where(manager.todo.eq(todo)),
				JPAExpressions.select(comment.count())
					.from(comment)
					.where(comment.todo.eq(todo))
			))
			.from(todo)
			.where(builder)
			.orderBy(todo.createdAt.desc())
			.offset(pageable.getOffset())
			.limit(pageable.getPageSize())
			.fetch();

		Long total = queryFactory
			.select(todo.count())
			.from(todo)
			.where(builder)
			.fetchOne();

		if (total == null) {
			total = 0L;
		}

		return new PageImpl<>(result, pageable, total);

	}
}
