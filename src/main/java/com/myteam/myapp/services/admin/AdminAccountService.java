package com.myteam.myapp.services.admin;

import java.util.List;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional

public class AdminAccountService {

	private final UserRepository userRepository;

	private static final User.Role ADMIN_ROLE = User.Role.ADMIN;

	public List<User> getAllAdmins() {
		return userRepository.findByRoleAndDeletedFlgFalse(ADMIN_ROLE);
	}

	public User createAdmin(User user) {
		//確認
		if (userRepository.existsByEmailAndDeletedFlgFalse(user.getEmail())) {
			throw new RuntimeException("メールが存在しています。");
		}

		user.setRole(ADMIN_ROLE);
		user.setDeletedFlg(false);

		return userRepository.save(user);
	}

	// update
	public User updateAdmin(Integer id, User updatedUser) {

		User admin = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("ユーザーが存在しません"));

		if (admin.getRole() != ADMIN_ROLE) {
			throw new RuntimeException("管理者ではありません");
		}

		admin.setUsername(updatedUser.getUsername());
		admin.setEmail(updatedUser.getEmail());

		//		if (updatedUser.getPasswordHash() != null &&
		//				!updatedUser.getPasswordHash().isBlank()) {
		//
		//			admin.setPasswordHash(
		//					PasswordHashUtil.hash(updatedUser.getPasswordHash()));
		//		}

		return userRepository.save(admin);
	}

	// delete
	public void deleteAdmin(Integer userId) {

		User admin = userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("ユーザーが存在しません"));

		if (admin.getRole() != ADMIN_ROLE) {
			throw new RuntimeException("管理者ではありません");
		}

		admin.setDeletedFlg(true);

		userRepository.save(admin);
	}
}
