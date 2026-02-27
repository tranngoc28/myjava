package com.myteam.myapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.myteam.myapp.entity.PasswordResetToken;

public interface PasswordResetTokenRepository
		extends JpaRepository<PasswordResetToken, Integer> {

	Optional<PasswordResetToken> findByToken(String token);

	List<PasswordResetToken> findByUserId(Integer userId);

	void deleteByUserId(Integer userId);
}
