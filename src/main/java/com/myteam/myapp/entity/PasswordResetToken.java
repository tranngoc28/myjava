package com.myteam.myapp.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "password_reset_tokens")
@Getter
@Setter
public class PasswordResetToken {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "user_id", nullable = false)
	private Integer userId;

	@Column(name = "token", nullable = false)
	private String token;

	@Column(name = "expiredAt", nullable = false)
	private Instant expiredAt;

	@Column(name = "used_flg", nullable = false)
	private boolean usedFlg = false;

	protected PasswordResetToken() {
	}

	public PasswordResetToken(Integer user_id, String token, Instant expired_at) {
		this.userId = user_id;
		this.token = token;
		this.expiredAt = expired_at;
		this.usedFlg = false;

	}

}