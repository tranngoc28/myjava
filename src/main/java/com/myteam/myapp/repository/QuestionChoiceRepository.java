package com.myteam.myapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.QuestionChoice;

@Repository
public interface QuestionChoiceRepository extends JpaRepository<QuestionChoice, Integer> {
	@Query("""
			    SELECT ch
			    FROM QuestionChoice ch
			    WHERE ch.question.questionId IN :questionIds
			    AND ch.deletedFlg = false
			""")
	List<QuestionChoice> findByQuestionIds(@Param("questionIds") List<Integer> questionIds);
}
