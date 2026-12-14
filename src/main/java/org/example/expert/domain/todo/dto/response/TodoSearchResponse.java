package org.example.expert.domain.todo.dto.response;

public class TodoSearchResponse {

	// 속성
	private String title;
	private Long managerCount;
	private Long commentCount;

	// 생성자
	public TodoSearchResponse(String title, Long managerCount, Long commentCount) {
		this.title = title;
		this.managerCount = managerCount;
		this.commentCount = commentCount;
	}

	// 기능
	public String getTitle() {
		return title;
	}

	public Long getManagerCount() {
		return managerCount;
	}

	public Long getCommentCount() {
		return commentCount;
	}
}
