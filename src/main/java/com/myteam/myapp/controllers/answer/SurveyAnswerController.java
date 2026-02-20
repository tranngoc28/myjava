package com.myteam.myapp.controllers.answer;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.entity.Category;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.services.answer.SurveyAnswerSubmitService;
import com.myteam.myapp.services.answer.SurveyAnswerTempService;
import com.myteam.myapp.services.answer.SurveyOverviewService;
import com.myteam.myapp.services.answer.SurveyQuestionService;
import com.myteam.myapp.services.security.CustomUserDetails;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/surveys")
public class SurveyAnswerController {

	private final SurveyOverviewService surveyOverviewService;
	private final SurveyQuestionService surveyQuestionService;
	private final SurveyAnswerTempService surveyAnswerTempService;
	private final SurveyAnswerSubmitService surveyAnswerSubmitService;
	//	private static final Logger log = surveyAnswerSubmitService.getLogger(SurveyAnswerController.class);

	@GetMapping("/{survey_id}/overview")
	public Survey getSurveyOverview(@PathVariable("survey_id") Integer surveyId) {
		System.out.println(surveyId);

		return surveyOverviewService.getSurveyInfo(surveyId);
	}

	@GetMapping("/{survey_id}/questions")
	public List<Category> getSurveyQuestion(@PathVariable("survey_id") Integer surveyId) {

		return surveyQuestionService.getSurveyStructure(surveyId);
	}

	@PostMapping("/{survey_id}/answers")
	public ResponseEntity<String> tempSave(
			@PathVariable("survey_id") Integer surveyId,
			@RequestParam Integer questionId,
			@RequestParam Integer choiceId,
			@AuthenticationPrincipal CustomUserDetails user) {

		//Integer userId = 1;
		surveyAnswerTempService.saveTempAnswer(
				surveyId,
				user.getUserId(),
				questionId,
				choiceId);
		System.out.println(SecurityContextHolder.getContext().getAuthentication());
		return ResponseEntity.ok("一時保存成功");
	}

	@PostMapping("/{survey_id}/submit")
	public ResponseEntity<String> submit(
			@PathVariable("survey_id") Integer surveyId,
			@AuthenticationPrincipal CustomUserDetails user) {

		surveyAnswerSubmitService.submit(surveyId, user.getUserId());

		return ResponseEntity.ok("送信成功");
	}

}