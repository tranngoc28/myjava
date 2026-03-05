package com.myteam.myapp.services.answer;

import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.Response;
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
                                BusinessException.ErrorType.SCREEN,
                                "surveys/error"
                        )
                );
    }

    public boolean hasUserAnswered(Integer surveyId, Integer userId) {

        Optional<Response> optionalResponse =
                responseRepository.findBySurveyIdAndUserId(surveyId, userId);

        if (optionalResponse.isEmpty()) {
            return false;
        }

        Response response = optionalResponse.get();

        return !"draft".equalsIgnoreCase(response.getStatus());
    }
    
    
}
