package com.myteam.myapp.controllers.answer;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myteam.myapp.entity.Category;
import com.myteam.myapp.entity.Survey;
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
	        @PathVariable("survey_id") Integer surveyId,
	        @AuthenticationPrincipal CustomUserDetails user,
	        Model model) {

	    Survey survey = surveyOverviewService.getSurveyInfo(surveyId);

	    boolean answered = surveyOverviewService
	            .hasUserAnswered(surveyId, user.getUserId());

	    model.addAttribute("survey", survey);
	    model.addAttribute("answered", answered);
	    model.addAttribute("today", LocalDate.now());

	    return "surveys/overview";
	}

	@GetMapping("/{survey_id}/questions")
    public String getSurveyQuestion(
            @PathVariable("survey_id") Integer surveyId,
            @AuthenticationPrincipal CustomUserDetails user,
            Model model) {

        List<Category> categories = surveyQuestionService.getSurveyStructure(surveyId);

        model.addAttribute("categories", categories);
        model.addAttribute("surveyId", surveyId);

        return "surveys/questions";
    }

//	@PostMapping("/{survey_id}/answers")
//	public ResponseEntity<String> tempSave(
//			@PathVariable("survey_id") Integer surveyId,
//			@RequestParam Integer questionId,
//			@RequestParam Integer choiceId,
//			@AuthenticationPrincipal CustomUserDetails user) {
//
//		//Integer userId = 1;
//		surveyAnswerTempService.saveTempAnswer(
//				surveyId,
//				user.getUserId(),
//				questionId,
//				choiceId);
//		System.out.println(SecurityContextHolder.getContext().getAuthentication());
//		return ResponseEntity.ok("一時保存成功");
//	}
//
//	@PostMapping("/{survey_id}/submit")
//	public ResponseEntity<String> submit(
//			@PathVariable("survey_id") Integer surveyId,
//			@AuthenticationPrincipal CustomUserDetails user) {
//
//		surveyAnswerSubmitService.submit(surveyId, user.getUserId());
//
//		return ResponseEntity.ok("送信成功");
//	}
	@PostMapping("/{survey_id}/answers")
    public String tempSave(
            @PathVariable("survey_id") Integer surveyId,
            @RequestParam Integer questionId,
            @RequestParam Integer choiceId,
            @AuthenticationPrincipal CustomUserDetails user,
            RedirectAttributes redirectAttributes) {
		Integer userId = 1;
        surveyAnswerTempService.saveTempAnswer(
                surveyId,
//                user.getUserId(),
                userId,
                questionId,
                choiceId
        );

        redirectAttributes.addFlashAttribute("message", "一時保存成功");

        return "redirect:/surveys/" + surveyId + "/questions";
    }

    
    @PostMapping("/{survey_id}/submit")
    public String submit(
            @PathVariable("survey_id") Integer surveyId,
            @AuthenticationPrincipal CustomUserDetails user,
            RedirectAttributes redirectAttributes) {

        surveyAnswerSubmitService.submit(surveyId, user.getUserId());

        redirectAttributes.addFlashAttribute("message", "送信成功");

        // Redirect về trang tổng quan sau khi submit
        return "redirect:/surveys/" + surveyId + "/overview";
    }
}