package com.myteam.myapp.services.admin;

import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.repository.UserRepository;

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

	public User getAdminById(Integer id) {

		return userRepository.findById(id)
				.filter(u -> u.getRole() == ADMIN_ROLE)
				.orElseThrow(() -> new BusinessException(
						"管理者が存在しません",
						BusinessException.ErrorType.SCREEN,

						"admin/form"));
	}

	//	public User createAdmin(User user) {
	//		//確認
	//		if (userRepository.existsByEmailAndDeletedFlgFalse(user.getEmail())) {
	//			throw new BusinessException(
	//					"メールが存在しています。",
	//					BusinessException.ErrorType.SCREEN,
	//					"admin/create");
	//		}
	//
	//		user.setRole(ADMIN_ROLE);
	//		user.setDeletedFlg(false);
	//
	//		return userRepository.save(user);
	//	}
	public User createAdmin(User user) {

		if (user == null) {
			throw new BusinessException(
					"入力データが無効です",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
			throw new BusinessException(
					"管理者名を入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
			throw new BusinessException(
					"メールアドレスを入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		String email = user.getEmail().trim().toLowerCase();

		if (email.length() > 255) {
			throw new BusinessException(
					"255文字以内で入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
			throw new BusinessException(
					"メールアドレスの形式が正しくありません",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		User existingUser = userRepository.findByEmail(email).orElse(null);

		if (existingUser != null && !existingUser.isDeletedFlg()) {
			throw new BusinessException(
					"既に登録されています",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		user.setEmail(email);
		user.setUsername(user.getUsername().trim());
		user.setRole(ADMIN_ROLE);
		user.setDeletedFlg(false);

		return userRepository.save(user);
	}

	//update
	public User updateAdmin(Integer id, User updatedUser) {

		User admin = userRepository.findById(id)
				.filter(u -> u.getRole() == ADMIN_ROLE)
				.orElseThrow(() -> new BusinessException(
						"管理者が存在しません",
						BusinessException.ErrorType.SCREEN,
						"admin/form"));

		if (updatedUser == null) {
			throw new BusinessException(
					"入力データが無効です",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (updatedUser.getUsername() == null ||
				updatedUser.getUsername().trim().isEmpty()) {

			throw new BusinessException(
					"管理者名を入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (updatedUser.getEmail() == null ||
				updatedUser.getEmail().trim().isEmpty()) {

			throw new BusinessException(
					"メールアドレスを入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		String newEmail = updatedUser.getEmail().trim().toLowerCase();

		if (newEmail.length() > 255) {
			throw new BusinessException(
					"255文字以内で入力してください",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (!newEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
			throw new BusinessException(
					"メールアドレスの形式が正しくありません",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		if (userRepository.existsByEmailAndDeletedFlgFalse(newEmail)
				&& !admin.getEmail().equals(newEmail)) {

			throw new BusinessException(
					"既に登録されています",
					BusinessException.ErrorType.SCREEN,
					"admin/form");
		}

		admin.setUsername(updatedUser.getUsername().trim());
		admin.setEmail(newEmail);

		return userRepository.save(admin);
	}

	// delete
	public void deleteAdmin(Integer userId) {

		User admin = userRepository.findById(userId)
				.orElseThrow(() -> new BusinessException("ユーザーが存在しません",
						BusinessException.ErrorType.SCREEN,
						"admin/list"));

		if (admin.getRole() != ADMIN_ROLE) {
			throw new BusinessException("管理者ではありません",
					BusinessException.ErrorType.SCREEN,
					"admin/list");
		}

		admin.setDeletedFlg(true);

		userRepository.save(admin);
	}
}
