package com.myteam.myapp.entity;

import java.time.Instant;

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
@Table(name = "survey_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SurveyUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "survey_user_id")
	private Integer surveyUserId;

	@Column(name = "survey_id", nullable = false)
	private Integer surveyId;

	@Column(name = "user_id", nullable = false)
	private Integer userId;

	@Column(name = "survey_role", nullable = false, length = 30)
	private String surveyRole; // 'viewer' /'respondent'

	@Column(name = "mail_sent_flg", nullable = false)
	private boolean mailSentFlg;

	@Column(name = "mail_sent_at")
	private Instant mailSentAt;

}