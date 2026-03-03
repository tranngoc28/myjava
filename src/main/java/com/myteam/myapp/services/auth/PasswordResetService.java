package com.myteam.myapp.services.auth;

import java.time.Instant;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.PasswordResetToken;
import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.PasswordResetTokenRepository;
import com.myteam.myapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

	private final PasswordResetTokenRepository passwordResetTokenRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

//	public PasswordResetToken validateToken(String token) {
//		//		System.out.println("token " + token);
//		PasswordResetToken resetToken = passwordResetTokenRepository
//				.findByToken(token)
//
//				.orElseThrow(() -> new IllegalArgumentException("トークンが存在しません。"));
//
//		if (resetToken.isUsedFlg()) {
//			throw new IllegalStateException("トークンが使用されました。");
//		}
//
//		if (isExpired(resetToken)) {
//			throw new IllegalStateException("有効期限が終了しました。");
//		}
//
//		return resetToken;
//	}
	public PasswordResetToken validateToken(String token) {

	    System.out.println("VALIDATING TOKEN: " + token);

	    Optional<PasswordResetToken> optional =
	            passwordResetTokenRepository.findByToken(token);

	    if (optional.isEmpty()) {
	        System.out.println("TOKEN NOT FOUND");
	        throw new RuntimeException("Token not found");
	    }

	    System.out.println("TOKEN OK");
	    return optional.get();
	}
	private boolean isExpired(PasswordResetToken token) {
		return token.getExpiredAt().isBefore(Instant.now());
	}

	public boolean isTokenExpired(String token) {
		return passwordResetTokenRepository
				.findByToken(token)
				.map(t -> t.isUsedFlg() || isExpired(t))
				.orElse(true);
	}

	
	public void resetPassword(String token,
			String newPassword,
			String confirmPassword) {

		validatePassword(newPassword, confirmPassword);

		PasswordResetToken resetToken = validateToken(token);

		User user = userRepository.findById(resetToken.getUserId())
				.orElseThrow(() -> new IllegalStateException("ユーザー存在しません。"));

		user.setPasswordHash(passwordEncoder.encode(newPassword));
		userRepository.save(user);

		resetToken.setUsedFlg(true);
		passwordResetTokenRepository.save(resetToken);
	}

	private void validatePassword(String password, String confirmPassword) {

		if (password == null || password.isBlank()) {
			throw new IllegalArgumentException("パスワードを入力してください。");
		}

		if (confirmPassword == null || confirmPassword.isBlank()) {
			throw new IllegalArgumentException("確認用パスワードを入力してください。");
		}

		if (!password.equals(confirmPassword)) {
			throw new IllegalArgumentException("パスワードが一致しません。");
		}

		if (password.length() < 8 || password.length() > 20) {
			throw new IllegalArgumentException(
					"パスワードは8文字〜20文字以内で入力してください。");
		}

		if (!password.matches("^[A-Za-z0-9!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]+$")) {
			throw new IllegalArgumentException(
					"パスワードは英大文字、英小文字、数字または記号のみで入力してください。");
		}
	}
}
