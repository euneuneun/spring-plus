package org.example.expert.domain.todo.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.example.expert.domain.todo.dto.response.TodoSearchResponse;
import org.example.expert.domain.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TodoRepository extends JpaRepository<Todo, Long>, TodoCustomRepository {

	@Query(value = "SELECT t FROM Todo t LEFT JOIN FETCH t.user u " +
		"WHERE (:weather IS NULL OR t.weather = :weather) " +
		"AND (:startDate IS NULL OR t.modifiedAt >= :startDate) " +
		"AND (:endDate IS NULL OR t.modifiedAt <= :endDate) " +
		"ORDER BY t.modifiedAt DESC",
		countQuery = "SELECT COUNT(t) FROM Todo t " +
			"WHERE (:weather IS NULL OR t.weather = :weather) " +
			"AND (:startDate IS NULL OR t.modifiedAt >= :startDate) " +
			"AND (:endDate IS NULL OR t.modifiedAt <= :endDate)")
	Page<Todo> searchTodos(@Param("weather") String weather, @Param("startDate") LocalDateTime startDate,
		@Param("endDate") LocalDateTime endDate, Pageable pageable);

	// @Query("SELECT t FROM Todo t " +
	// 	"LEFT JOIN t.user " +
	// 	"WHERE t.id = :todoId")
	// Optional<Todo> findByIdWithUser(@Param("todoId") Long todoId);
}
