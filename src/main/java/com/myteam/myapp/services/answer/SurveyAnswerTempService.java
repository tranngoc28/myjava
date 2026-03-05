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

		if (!"OPEN".equals(survey.getStatus())) {
			throw new RuntimeException("公開中のアンケートではありません");

		}
		//		System.out.println("==== SERVICE START ====");
		//		System.out.println("surveyId = " + surveyId);
		//		System.out.println("userId = " + userId);
		//		System.out.println("questionId = " + questionId);
		//		System.out.println("choiceId = " + choiceId);
		//回答選択
		// Responseが存在しなければ新規作成する。
		// 既に存在する場合は作成せず、そのまま取得する。
		Response response = responseRepository
				.findBySurveyIdAndUserId(surveyId, userId)
				.orElse(null);

		if (response == null) {
			response = Response.builder()
					.surveyId(surveyId)
					.userId(userId)
					.status("draft")
					.build();

			response = responseRepository.save(response);
		}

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

	public void saveDraft(Integer surveyId, Integer userId) {

		validateHasAnyAnswer(surveyId, userId);

	}

	private void validateHasAnyAnswer(Integer surveyId, Integer userId) {

		boolean hasAnswer = responseRepository.existsBySurveyIdAndUserId(
				surveyId, userId);

		if (!hasAnswer) {
			throw new IllegalStateException(
					"まだ回答がありません。少なくとも1問選択してください。");
		}
	}
}
