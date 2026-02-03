package com.myteam.myapp.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.repository.UserRepository;

@Service
public class LoginService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public LoginService(UserRepository userRepository,
			PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public User authenticate(LoginParam param) {

		// 1. Validate input
		param.validate();

		// 2. Check user existence
		User user = userRepository.findByEmail(param.getEmail())
				.orElseThrow(() -> new IllegalArgumentException(
						"メールアドレスまたはパスワードが正しくありません。"));

		// 3. Check password
		if (!passwordEncoder.matches(param.getPassword(), user.getPasswordHash())) {
			throw new IllegalArgumentException(
					"メールアドレスまたはパスワードが正しくありません。");
		}

		// 4. Check status (logical delete)
		if (user.isDeletedFlg()) {
			throw new IllegalArgumentException("無効なユーザーです。");
		}

		// 5. Success → return User for session
		return user;

	}

	// BusinessException = 403
	public void checkAdmin(User user) {

		if (user == null) {
			throw new BusinessException("ログインしてください。(403)");
		}

		if (!"ADMIN".equals(user.getRole())) {
			throw new BusinessException("この操作を行う権限がありません。(403)");
		}

		//DEBUG check error 403
		//		if (user == null) {
		//			throw new BusinessException("この操作を行う権限がありません。");
		//		}
		//
		//		System.out.println("DEBUG ROLE = [" + user.getRole() + "]");
		//
		//		if (!"ADMIN".equals(user.getRole())) {
		//			throw new BusinessException("この操作を行う権限がありません。");
		//		}

	}

}
