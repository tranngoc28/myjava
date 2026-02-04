package com.myteam.myapp.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.SurveyUsers;

import jakarta.transaction.Transactional;

@Repository
public interface SurveyUserRepository extends JpaRepository<SurveyUsers, Integer> {

	List<SurveyUsers> findBySurveyId(Integer surveyId);

	@Modifying
	@Transactional
	@Query("UPDATE SurveyUsers su SET su.mailSentFlg = :status, su.mailSentAt = :sentAt " +
			"WHERE su.surveyId = :surveyId")
	int updateMailSentStatus(
			@Param("surveyId") Integer surveyId,
			@Param("status") boolean status,
			@Param("sentAt") Instant sentAt);

	@Query("SELECT su FROM SurveyUsers su WHERE su.surveyId = :surveyId AND su.surveyRole = 'respondent'")
	List<SurveyUsers> findRespondentsBySurveyId(@Param("surveyId") Integer surveyId);
}