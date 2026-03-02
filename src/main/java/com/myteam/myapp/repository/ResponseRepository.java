package com.myteam.myapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Response;

@Repository
public interface ResponseRepository
		extends JpaRepository<Response, Integer> {

	Optional<Response> findBySurveyIdAndUserId(
			Integer surveyId, Integer userId);
	
	boolean existsBySurveyIdAndUserId(Integer surveyId, Integer userId);
}
