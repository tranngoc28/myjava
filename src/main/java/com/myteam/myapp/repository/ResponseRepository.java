package com.myteam.myapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Response;

@Repository
public interface ResponseRepository
		extends JpaRepository<Response, Integer> {

	boolean existsBySurveyIdAndUserId(
			Integer surveyId, Integer userId);
}
