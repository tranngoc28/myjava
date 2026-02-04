package com.myteam.myapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "surveys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Surveys {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long survey_id;

	private String title;

	private String description;

	@Column(name = "respondent_start_at")
	private LocalDateTime respondentStartAt;

	@Column(name = "respondent_end_at")
	private LocalDateTime respondentEndAt;

	@Column(name = "status", nullable = false, length = 30)
	private String status;

	@Column(name = "created_at")
	private LocalDateTime createdAt;
}