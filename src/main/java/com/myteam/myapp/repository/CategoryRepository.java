package com.myteam.myapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

	@Query("""
			    SELECT c
			    FROM Category c
			    LEFT JOIN FETCH c.question q
			    WHERE c.survey.surveyId = :surveyId
			""")
	List<Category> findCategoriesWithQuestions(@Param("surveyId") Integer surveyId);
}