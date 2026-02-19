package com.myteam.myapp.controllers.answer;

import java.util.List;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.entity.Category;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.services.answer.SurveyAnswerTempService;
import com.myteam.myapp.services.answer.SurveyOverviewService;
import com.myteam.myapp.services.answer.SurveyQuestionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/surveys")
public class SurveyAnswerController {

	private final SurveyOverviewService surveyOverviewService;
	private final SurveyQuestionService surveyQuestionService;
	private final SurveyAnswerTempService surveyAnswerTempService;
	//	private static final Logger log = LoggerFactory.getLogger(SurveyAnswerController.class);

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
			@PathVariable Integer surveyId,
			@RequestParam Integer questionId,
			@RequestParam Integer choiceId,
			Authentication authentication) {

		Integer userId = getUserId(authentication);

		surveyAnswerTempService.saveTempAnswer(
				surveyId,
				userId,
				questionId,
				choiceId);

		return ResponseEntity.ok("一時保存成功");
	}

	private Integer getUserId(Authentication authentication) {

		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

		return userDetails.getUserId();
	}

}