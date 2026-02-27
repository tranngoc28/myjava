package com.myteam.myapp.services.auth;

import java.time.Instant;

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

	public PasswordResetToken validateToken(String token) {
		//		System.out.println("token " + token);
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

	public void resetPassword(String token, String newPassword) {
		PasswordResetToken resetToken = validateToken(token);

		User user = userRepository.findById(resetToken.getUserId())
				.orElseThrow(() -> new IllegalStateException("ユーザー存在しません。"));

		//		user.setPasswordHash(PasswordHashUtil.hash(newPassword));//util
		user.setPasswordHash(passwordEncoder.encode(newPassword));
		System.out.println("Password encoded");
		userRepository.save(user);
		System.out.println("User saved");

		resetToken.setUsedFlg(true);
		passwordResetTokenRepository.save(resetToken);
	}
}
