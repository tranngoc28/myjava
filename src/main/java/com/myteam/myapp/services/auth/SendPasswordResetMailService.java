package com.myteam.myapp.services.auth;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.PasswordResetToken;
import com.myteam.myapp.entity.User;
import com.myteam.myapp.mail.service.MailService;
import com.myteam.myapp.repository.PasswordResetTokenRepository;
import com.myteam.myapp.repository.UserRepository;

@Service
public class SendPasswordResetMailService {

	private final UserRepository userRepository;
	private final PasswordResetTokenRepository tokenRepository;
	private final MailService mailService;

	public SendPasswordResetMailService(
			UserRepository userRepository,
			PasswordResetTokenRepository tokenRepository,
			MailService mailService) {
		this.userRepository = userRepository;
		this.tokenRepository = tokenRepository;
		this.mailService = mailService;
	}

	public void authenticate(String email) {

		// 1️ validate
		if (email == null || email.isBlank()) {
			throw new IllegalArgumentException("メールアドレスを入力してください。");
		}

		// 2️ check user
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new IllegalArgumentException("このメールアドレスは登録されていません。"));

		// 3 check token use
		List<PasswordResetToken> oldTokens = tokenRepository.findByUserId(user.getUserId());

		for (PasswordResetToken oldToken : oldTokens) {
			if (!oldToken.isUsedFlg()) {
				tokenRepository.delete(oldToken);
			}
		}

		// 4 generate token
		// time-zone=UTCのため、9時間と有効期限の30分を追加してdbに保存する
		String token = UUID.randomUUID().toString();
		Instant expiredAt = Instant.now().plus(30, ChronoUnit.MINUTES);

		// 5 save DB
		PasswordResetToken entity = new PasswordResetToken(
				user.getUserId(),
				token,
				expiredAt);
		tokenRepository.save(entity);

		// 6 send mail
		String subject = "パスワード再設定のご案内";
		String body = "以下のリンクをクリックしてパスワードを設定してください。\n\n" +
				"http://localhost:8080/auth/password?token=" + token + "\n\n" +
				"※ このリンクは30分間有効です。";

		mailService.send(email, subject, body);
	}
}
