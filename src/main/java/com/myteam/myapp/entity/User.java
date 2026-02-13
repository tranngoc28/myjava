package com.myteam.myapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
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

	// ✅ GỘP ENUM VÀO ĐÂY
	public enum Role {
		USER, ADMIN, SUPERADMIN
	}
}
