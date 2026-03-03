package com.myteam.myapp.services.answer;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.repository.ResponseRepository;
import com.myteam.myapp.repository.SurveyRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SurveyOverviewService {

    private final SurveyRepository surveyRepository;
    private final ResponseRepository responseRepository;

    public Survey getSurveyInfo(Integer userId) {

        return surveyRepository
                .findLatestSurveyByUserId(userId, PageRequest.of(0, 1))
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new BusinessException(
                                "アンケートが存在しません",
                                BusinessException.ErrorType.PAGE,
                                null
                        )
                );
    }

    public boolean hasUserAnswered(Integer surveyId, Integer userId) {

        return responseRepository
                .existsBySurveyIdAndUserId(surveyId, userId);
    }
    
    
}
