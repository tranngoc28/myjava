package com.myteam.myapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Integer> {

	List<Question> findBySurveySurveyIdAndDeletedFlgFalseOrderBySortOrder(Integer surveyId);

	List<Question> findBySurveySurveyIdAndCategoryCategoryIdAndDeletedFlgFalseOrderBySortOrder(
			Integer surveyId, Integer categoryId);

	@Query("""
			    SELECT q
			    FROM Question q
			    LEFT JOIN FETCH q.category
			    WHERE q.survey.surveyId = :surveyId
			    AND q.deletedFlg = false
			    ORDER BY q.sortOrder
			""")
	List<Question> findBySurveyWithCategory(@Param("surveyId") Integer surveyId);

	@Query("""
			SELECT q
			FROM Question q
			WHERE q.survey.id = :surveyId
			AND q.requiredFlg = true
			AND q.deletedFlg = false
			ORDER BY q.sortOrder

			""")

	List<Question> findRequiredQuestionsBySurveyId(@Param("surveyId") Integer surveyId);

}
