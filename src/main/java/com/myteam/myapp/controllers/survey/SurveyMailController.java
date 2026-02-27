package com.myteam.myapp.controllers.survey;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.services.survey.SurveyMailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/surveys")
@RequiredArgsConstructor
public class SurveyMailController {

	private final SurveyMailService surveyMailService;

	@PostMapping("/{id}/send-start-mail")
	public ResponseEntity<String> sendStartMail(@PathVariable Integer id) {
		surveyMailService.sendSurveyNotification(id, "START");
		return ResponseEntity.ok("開始メール送信完了");
	}

	@PostMapping("/{id}/send-end-mail")
	public ResponseEntity<String> sendEndMail(@PathVariable Integer id) {
		surveyMailService.sendSurveyNotification(id, "END");
		return ResponseEntity.ok("終了メール送信完了");
	}
}