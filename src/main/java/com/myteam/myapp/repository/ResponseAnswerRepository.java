package com.myteam.myapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myteam.myapp.entity.ResponseAnswer;

@Repository
public interface ResponseAnswerRepository
		extends JpaRepository<ResponseAnswer, Integer> {

	Optional<ResponseAnswer> findByResponseIdAndQuestionId(
			Integer responseId, Integer questionId);

	List<ResponseAnswer> findByResponseId(Integer responseId);

	void deleteByResponseId(Integer responseId);
}
