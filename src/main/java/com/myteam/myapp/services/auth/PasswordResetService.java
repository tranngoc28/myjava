package com.myteam.myapp.services.auth;

import java.time.Instant;

import jakarta.transaction.Transactional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.PasswordResetToken;
import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.PasswordResetTokenRepository;
import com.myteam.myapp.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@Transactional
@Service
@RequiredArgsConstructor
public class PasswordResetService {

	private final PasswordResetTokenRepository passwordResetTokenRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public PasswordResetToken validateToken(String token) {
		//		System.out.println("token " + token);
		
		if (token == null || token.isBlank()) {
			throw new IllegalArgumentException("トークンが不正です。");
		}
		
		PasswordResetToken resetToken = passwordResetTokenRepository
				.findByToken(token)

				.orElseThrow(() -> new IllegalArgumentException("トークンが存在しません。"));

		if (resetToken.isUsedFlg()) {
			throw new IllegalStateException("トークンが使用されました。");
		}

		if (isExpired(resetToken)) {
			throw new IllegalStateException("有効期限が終了しました。");
		}
		

		return resetToken;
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
		
		if (newPassword == null || newPassword.isBlank()) {
			throw new IllegalArgumentException("パスワードを入力してください。");
		}

		//  confirm empty
		if (confirmPassword == null || confirmPassword.isBlank()) {
			throw new IllegalArgumentException("確認用パスワードを入力してください。");
		}

		//  half-width check
		String regex = "^[\\x21-\\x7E]+$";
		if (!newPassword.matches(regex)) {
			throw new IllegalArgumentException("パスワードは半角英数字・記号のみ入力してください。");
		}

		// length check
		if (newPassword.length() < 8 || newPassword.length() > 20) {
			throw new IllegalArgumentException("パスワードは8文字～20文字以内で入力してください。");
		}

		// match check
		if (!newPassword.equals(confirmPassword)) {
			throw new IllegalArgumentException("パスワードが一致しません。");
		}
		PasswordResetToken resetToken = validateToken(token);

		User user = userRepository.findById(resetToken.getUserId())
				.orElseThrow(() -> new IllegalStateException("ユーザー存在しません。"));

		//		user.setPasswordHash(PasswordHashUtil.hash(newPassword));//util
		user.setPasswordHash(passwordEncoder.encode(newPassword));
		
		userRepository.save(user);
		

		resetToken.setUsedFlg(true);
		passwordResetTokenRepository.save(resetToken);
	}
}
