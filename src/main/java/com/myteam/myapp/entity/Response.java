package com.myteam.myapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "responses", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "survey_id", "user_id" })
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Response {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "response_id")
	private Integer responseId;

	@Column(name = "survey_id", nullable = false)
	private Integer surveyId;

	@Column(name = "user_id", nullable = false)
	private Integer userId;

	@Column(nullable = false)
	private String status = "draft";
	// draft / submitted

	@Column(name = "submitted_at")
	private LocalDateTime submittedAt;
}