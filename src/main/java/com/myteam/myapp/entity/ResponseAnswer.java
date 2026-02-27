package com.myteam.myapp.entity;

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
@Table(name = "response_answers", uniqueConstraints = {
		@UniqueConstraint(columnNames = { "response_id", "question_id" })
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseAnswer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "response_answer_id")
	private Integer responseAnswerId;

	@Column(name = "response_id", nullable = false)
	private Integer responseId;

	@Column(name = "question_id", nullable = false)
	private Integer questionId;

	@Column(name = "choice_id")
	private Integer choiceId;
}