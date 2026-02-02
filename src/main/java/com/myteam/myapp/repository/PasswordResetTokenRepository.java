package com.myteam.myapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myteam.myapp.entity.PasswordResetToken;

public interface PasswordResetTokenRepository
		extends JpaRepository<PasswordResetToken, Long> {

	Optional<PasswordResetToken> findByToken(String token);

	Optional<PasswordResetToken> findByUserId(Long userId);

	void deleteByUserId(Long userId);
}
