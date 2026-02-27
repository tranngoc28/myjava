package com.myteam.myapp.services.answer;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Question;
import com.myteam.myapp.entity.Response;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.repository.QuestionRepository;
import com.myteam.myapp.repository.ResponseAnswerRepository;
import com.myteam.myapp.repository.ResponseRepository;
import com.myteam.myapp.repository.SurveyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SurveyAnswerSubmitService {

	private final SurveyRepository surveyRepository;
	private final QuestionRepository questionRepository;
	private final ResponseRepository responseRepository;
	private final ResponseAnswerRepository responseAnswerRepository;

	public void submit(Integer surveyId, Integer userId) {

		// 必須・存在・状態チェック
		if (surveyId == null) {
			throw new RuntimeException("アンケートが存在しません");
		}
		Survey survey = surveyRepository.findById(surveyId)
				.orElseThrow(() -> new RuntimeException("アンケートが存在しません"));

		if (!"open".equals(survey.getStatus())) {
			throw new RuntimeException("公開中のアンケートではありません");

		}
		Response response = responseRepository
				.findBySurveyIdAndUserId(surveyId, userId)
				.orElseThrow(() -> new RuntimeException("アンケートが存在しません"));
		
		if (survey.getRespondentStartAt() != null &&
				survey.getRespondentStartAt().isAfter(LocalDateTime.now())) {
			throw new RuntimeException("まだ回答期間ではありません");
		}
		
		if (survey.getRespondentEndAt() != null &&
				survey.getRespondentEndAt().isBefore(LocalDateTime.now())) {
			throw new RuntimeException("回答期限が終了しています");
		}

		List<Question> requiredQuestions = questionRepository.findRequiredQuestionsBySurveyId(surveyId);
		for (Question q : requiredQuestions) {
			boolean answered = responseAnswerRepository
					.findByResponseIdAndQuestionId(response.getResponseId(), q.getQuestionId())
					.isPresent();
			if (!answered) {
				throw new RuntimeException("未回答の必須質問があります");
			}
		}

		if ("submitted".equals(response.getStatus())) {
			throw new RuntimeException("既に送信されています");
		}

		response.setStatus("submitted");
		response.setSubmittedAt(LocalDateTime.now());

		responseRepository.save(response);

	}
}
