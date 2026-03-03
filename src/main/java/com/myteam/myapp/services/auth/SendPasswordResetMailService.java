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

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SendPasswordResetMailService {

	private final UserRepository userRepository;
	private final PasswordResetTokenRepository tokenRepository;
	private final MailService mailService;

	public void authenticate(String email) {

		// 1️ validate
		if (email == null || email.isBlank()) {
			throw new IllegalArgumentException("メールアドレスを入力してください。");
		}
		// check length
		if (email.length() > 255) {
			throw new IllegalArgumentException("メールアドレスは255文字以内で入力してください。");
		}
		// check format
	    String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	    if (!email.matches(emailRegex)) {
	        throw new IllegalArgumentException("メールアドレスの形式が正しくありません。");
	    }

		//  check user
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new IllegalArgumentException("このメールアドレスは登録されていません。"));

		//  check token use
		List<PasswordResetToken> oldTokens = tokenRepository.findByUserId(user.getUserId());

		for (PasswordResetToken oldToken : oldTokens) {
			if (!oldToken.isUsedFlg()) {
				tokenRepository.delete(oldToken);
			}
		}

		//  generate token
		// time-zone=UTCのため、9時間と有効期限の30分を追加してdbに保存する
		String token = UUID.randomUUID().toString();
		Instant expiredAt = Instant.now().plus(30, ChronoUnit.MINUTES);

		//  save DB
		PasswordResetToken entity = new PasswordResetToken(
				user.getUserId(),
				token,
				expiredAt);
		tokenRepository.save(entity);

		//  send mail
		String subject = "パスワード再設定のご案内";
		String body = "以下のリンクをクリックしてパスワードを設定してください。\n\n" +
				"http://localhost:8080/auth/password?token=" + token + "\n\n" +
				"※ このリンクは30分間有効です。";

		mailService.send(email, subject, body);
	}
}
