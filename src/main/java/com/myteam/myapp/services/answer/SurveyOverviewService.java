package com.myteam.myapp.services.answer;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.repository.SurveyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SurveyOverviewService {

	private final SurveyRepository surveyRepository;

	public Survey getSurveyInfo(Integer surveyId) {

		Survey survey = surveyRepository.findById(surveyId)

				.orElseThrow(() -> new RuntimeException("アンケートが存在しません"));

		if (!"open".equals(survey.getStatus())) {
			throw new RuntimeException("公開中のアンケートではありません");

		}
		return survey;
	}

}
