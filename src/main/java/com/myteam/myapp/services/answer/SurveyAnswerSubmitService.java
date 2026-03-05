package com.myteam.myapp.services.answer;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Question;
import com.myteam.myapp.entity.Response;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.exception.BusinessException;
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

		Survey survey = surveyRepository.findById(surveyId)
	            .orElseThrow(() -> new BusinessException(
	                    "アンケートが存在しません",
	                    BusinessException.ErrorType.PAGE,
	                    "surveys/" + surveyId + "/questions"
	            ));

	    if (!"OPEN".equals(survey.getStatus())) {
	        throw new BusinessException(
	                "公開中のアンケートではありません",
	                BusinessException.ErrorType.PAGE,
	                "surveys/" + surveyId + "/questions"
	        );
	    }

	    if (survey.getRespondentStartAt() != null &&
	            survey.getRespondentStartAt().isAfter(LocalDateTime.now())) {
	        throw new BusinessException(
	                "まだ回答期間ではありません",
	                BusinessException.ErrorType.PAGE,
	                "surveys/" + surveyId + "/questions"
	        );
	    }

	    if (survey.getRespondentEndAt() != null &&
	            survey.getRespondentEndAt().isBefore(LocalDateTime.now())) {
	        throw new BusinessException(
	                "回答期限が終了しています",
	                BusinessException.ErrorType.PAGE,
	                "surveys/" + surveyId + "/questions"
	        );
	    }

	    Response response = responseRepository
	            .findBySurveyIdAndUserId(surveyId, userId)
	            .orElseThrow(() -> new BusinessException(
	                    "回答情報が存在しません",
	                    BusinessException.ErrorType.PAGE,
	                    "surveys/" + surveyId + "/questions"
	            ));

	    // 🔥 Quan trọng: chỉ cho submit khi đang draft
	    if (!"draft".equals(response.getStatus())) {
	        throw new BusinessException(
	                "既に送信されています",
	                BusinessException.ErrorType.PAGE,
	                "surveys/" + surveyId + "/questions"
	        );
	    }

	    // 🔎 Check required questions
	    List<Question> requiredQuestions =
	            questionRepository.findRequiredQuestionsBySurveyId(surveyId);

	    for (Question q : requiredQuestions) {
	        boolean answered = responseAnswerRepository
	                .findByResponseIdAndQuestionId(
	                        response.getResponseId(),
	                        q.getQuestionId())
	                .isPresent();

	        if (!answered) {
	            throw new BusinessException(
	                    "未回答の必須質問があります",
	                    BusinessException.ErrorType.PAGE,
	                    "surveys/" + surveyId + "/questions"
	            );
	        }
	    }

	    response.setStatus("SUBMITTED");
	    response.setSubmittedAt(LocalDateTime.now());
	    responseRepository.save(response);
	}
}
