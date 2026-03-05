package com.myteam.myapp.controllers.answer;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myteam.myapp.entity.Category;
import com.myteam.myapp.entity.Survey;
import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.services.answer.SurveyAnswerSubmitService;
import com.myteam.myapp.services.answer.SurveyAnswerTempService;
import com.myteam.myapp.services.answer.SurveyOverviewService;
import com.myteam.myapp.services.answer.SurveyQuestionService;
import com.myteam.myapp.services.security.CustomUserDetails;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/surveys")
public class SurveyAnswerController {

	private final SurveyOverviewService surveyOverviewService;
	private final SurveyQuestionService surveyQuestionService;
	private final SurveyAnswerTempService surveyAnswerTempService;
	private final SurveyAnswerSubmitService surveyAnswerSubmitService;

	@GetMapping("/{survey_id}/overview")
	public String getSurveyOverview(
			@AuthenticationPrincipal CustomUserDetails user,
			Model model) {

		Survey survey = surveyOverviewService
				.getSurveyInfo(user.getUserId());

		boolean answered = surveyOverviewService
				.hasUserAnswered(
						survey.getSurveyId(),
						user.getUserId());

		boolean isFinalized = "AGGREGATED".equals(survey.getStatus()) || "CLOSED".equals(survey.getStatus());
		boolean isOpen = "OPEN".equals(survey.getStatus());
		if (!isOpen && !isFinalized) {
			throw new BusinessException(
					"申し訳ありません。\r\n"
							+ "指定されたアンケートは存在しません。",
					BusinessException.ErrorType.SCREEN,
					"surveys/error");
		}

		model.addAttribute("survey", survey);
		model.addAttribute("answered", answered);
		model.addAttribute("isFinalized", isFinalized);
		model.addAttribute("isOpen", isOpen);

		return "surveys/overview";
	}

	@GetMapping("/{survey_id}/questions")
	public String getSurveyQuestion(
			@PathVariable("survey_id") Integer surveyId,
			@AuthenticationPrincipal CustomUserDetails user,
			Model model) {

		List<Category> categories = surveyQuestionService.getSurveyStructure(surveyId);
		Map<Integer, Integer> draftAnswers =
	            surveyQuestionService.getUserDraftAnswers(
	                    surveyId,
	                    user.getUserId()
	            );
		model.addAttribute("categories", categories);
		model.addAttribute("surveyId", surveyId);
		model.addAttribute("draftAnswers", draftAnswers);

		return "surveys/questions";
	}

	@PostMapping("/{survey_id}/answers")
	@ResponseBody
	public ResponseEntity<?> tempSave(
	        @PathVariable("survey_id") Integer surveyId,
	        @RequestParam Integer questionId,
	        @RequestParam Integer choiceId,
	        @AuthenticationPrincipal CustomUserDetails user) {

	    surveyAnswerTempService.saveTempAnswer(
	            surveyId,
	            user.getUserId(),
	            questionId,
	            choiceId);

	    return ResponseEntity.ok().build();
	}
	@PostMapping("/{survey_id}/answers/draft")
	public String saveDraft(
	        @PathVariable("survey_id") Integer surveyId,
	        @AuthenticationPrincipal CustomUserDetails user,
	        RedirectAttributes redirectAttributes) {

	    try {

	        surveyAnswerTempService.saveDraft(
	                surveyId,
	                user.getUserId());

	        redirectAttributes.addFlashAttribute(
	                "successMessage",
	                "一時保存しました。");

	    } catch (IllegalStateException e) {

	        redirectAttributes.addFlashAttribute(
	                "errorMessage",
	                e.getMessage());
	    }

	    return "redirect:/surveys/" + surveyId + "/questions";
	}

	@PostMapping("/{survey_id}/answers/submit")
	public String submit(
			@PathVariable("survey_id") Integer surveyId,
			@AuthenticationPrincipal CustomUserDetails user,
			RedirectAttributes redirectAttributes) {

		surveyAnswerSubmitService.submit(surveyId, user.getUserId());

		redirectAttributes.addFlashAttribute("successMessage", "ご回答ありがとうございました。アンケートの送信が完了しました。");

		return "redirect:/surveys/complete";
	}
	@GetMapping("/complete")
	public String complete() {
	    return "surveys/survey_complete";
	}
}