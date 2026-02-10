package com.myteam.myapp.services.survey;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.myteam.myapp.entity.SurveyUsers;
import com.myteam.myapp.entity.Surveys;
import com.myteam.myapp.entity.User;
import com.myteam.myapp.mail.service.MailService;
import com.myteam.myapp.repository.SurveyRepository;
import com.myteam.myapp.repository.SurveyUserRepository;
import com.myteam.myapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SurveyMailService {

	private final SurveyRepository surveyRepository;
	private final SurveyUserRepository surveyUserRepository;
	private final UserRepository userRepository;
	private final MailService mailService;

	@Transactional
	public void sendSurveyNotification(Integer surveyId, String type) {

		Surveys survey = surveyRepository.findById(surveyId)
				.orElseThrow(() -> new RuntimeException("アンケートが存在しません " + surveyId));

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
		String startTime = survey.getRespondentStartAt().format(formatter);
		String endTime = survey.getRespondentEndAt().format(formatter);

		String loginLink = "http://localhost:8080/login";
		String subject = ("START".equals(type) ? "【開始】" : "【終了】") + survey.getTitle();
		String actionText = "START".equals(type) ? "開始" : "終了";

		Set<String> recipientEmails = new HashSet<>();

		List<SurveyUsers> surveyUsers = surveyUserRepository.findBySurveyId(surveyId);
		String targetRole = type.equals("START")
				? "respondent"
				: "viewer";
		//
		//		for (SurveyUsers su : surveyUsers) {
		//			if (targetRole.equalsIgnoreCase(su.getSurveyRole())) {
		//				userRepository.findById(su.getUserId()).ifPresent(user -> {
		//					if (!user.isDeletedFlg()) {
		//						recipientEmails.add(user.getEmail());
		//					}
		//				});
		//			}
		//		}
		//
		//		List<User> admins = userRepository.findAdminUsers();
		//		for (User admin : admins) {
		//			if (!admin.isDeletedFlg()) {
		//				recipientEmails.add(admin.getEmail());
		//			}
		//		}
		List<Long> userIds = surveyUsers.stream()
				.filter(su -> targetRole.equalsIgnoreCase(su.getSurveyRole()))
				.map(SurveyUsers::getUserId)
				.toList();

		if (!userIds.isEmpty()) {

			List<User> users = userRepository.findByUserIdInAndDeletedFlgFalse(userIds);

			users.forEach(user -> recipientEmails.add(user.getEmail()));
		}

		List<User> admins = userRepository.findByRoleInAndDeletedFlgFalse(
				List.of(User.Role.ADMIN, User.Role.SUPER_ADMIN));

		admins.forEach(admin -> recipientEmails.add(admin.getEmail()));

		String bodyTemplate = "お疲れ様です。社員満足度システム管理者です。\n" +
				"以下のアンケートが%sので、お知らせいたしますs。\n\n" +
				"■ アンケート「%s」が%sされました。\n" +

				"■ 実施期間\n" +
				"・開始日時：%s\n" +
				"・終了日時：%s\n\n" +
				"内容の確認は、以下のリンクよりログインして行いください。\n" +
				"URL: %s\n\n" +
				"ご協力のほど、よろしくお願いいたします。\n" +
				"--------------------------------------------------\n" +
				"※本メールはシステムより自動送信されています。";

		String body = String.format(bodyTemplate, survey.getTitle(), survey.getTitle(), actionText, startTime, endTime,
				loginLink);

		for (String email : recipientEmails) {
			mailService.send(email, subject, body);
		}

		surveyUserRepository.updateMailSentStatus(surveyId, true, Instant.now());
	}
}