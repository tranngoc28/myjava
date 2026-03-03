package com.myteam.myapp.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Survey;

@Repository
public interface SurveyRepository extends JpaRepository<Survey, Integer> {
	@Query("""
		    SELECT s FROM Survey s
		    JOIN SurveyUser su ON s.surveyId = su.surveyId
		    WHERE su.userId = :userId
		    ORDER BY s.createdAt DESC
		""")
		Page<Survey> findLatestSurveyByUserId(
		        @Param("userId") Integer userId,
		        Pageable pageable);

}