package com.myteam.myapp.entity;

import java.time.LocalDateTime;

import com.myteam.myapp.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")

public class User {

	@Id
	@Column(name = "user_id")
	private Integer userId;

	private String username;

	private String email;

	@Column(name = "password_hash")
	private String passwordHash;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Role role;

	@Column(name = "deleted_flg")
	private boolean deletedFlg;

	private Integer departmentId;
	private LocalDateTime createdAt;

	// ===== getter / setter =====

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	//	public boolean isDeleted() {
	//		return deletedFlg;
	//	}

	public boolean isDeletedFlg() {
		return deletedFlg;
	}

	//	public Boolean getDeletedFlg() {
	//		return deletedFlg;
	//	}

	public void setDeletedFlg(boolean deletedFlg) {
		this.deletedFlg = deletedFlg;
	}
}