package com.myteam.myapp.services.answer;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Response;
import com.myteam.myapp.entity.ResponseAnswer;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.repository.ResponseAnswerRepository;
import com.myteam.myapp.repository.ResponseRepository;
import com.myteam.myapp.repository.SurveyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SurveyAnswerTempService {

	private final SurveyRepository surveyRepository;
	private final ResponseRepository responseRepository;
	private final ResponseAnswerRepository responseAnswerRepository;

	public void saveTempAnswer(Integer surveyId, Integer userId, Integer questionId, Integer choiceId) {

		// 必須・存在・状態チェック
		if (surveyId == null) {
			throw new RuntimeException("アンケートが存在しません");
		}
		Survey survey = surveyRepository.findById(surveyId)
				.orElseThrow(() -> new RuntimeException("アンケートが存在しません"));

		if (!"open".equals(survey.getStatus())) {
			throw new RuntimeException("公開中のアンケートではありません");

		}
		//回答選択
		Response response = responseRepository
				.findBySurveyIdAndUserId(surveyId, userId)
				.orElseGet(() -> {
					Response newResponse = Response.builder()
							.surveyId(surveyId)
							.userId(userId)
							.status("0")
							.build();
					return responseRepository.save(newResponse);
				});

		response.setStatus("0");

		//一時保存
		ResponseAnswer answer = responseAnswerRepository
				.findByResponseIdAndQuestionId(
						response.getResponseId(), questionId)
				.orElse(ResponseAnswer.builder()
						.responseId(response.getResponseId())
						.questionId(questionId)
						.build());

		answer.setChoiceId(choiceId);

		responseAnswerRepository.save(answer);

	}
}
