package com.myteam.myapp.service.login;

public class LoginParam {

	private final String email;
	private final String password;

	// Constructor
	public LoginParam(String email, String password) {
		this.email = email;
		this.password = password;
	}

	// Getter
	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	// Validation theo 仕様書
	public void validate() {
		if (email == null || email.isBlank()) {
			throw new IllegalArgumentException("メールアドレスを入力してください。");
		}

		if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			throw new IllegalArgumentException("メールアドレスの形式が正しくありません。");
		}

		if (password == null || password.isBlank()) {
			throw new IllegalArgumentException("パスワードを入力してください。");
		}

		if (password.length() < 8 || password.length() > 20) {
			throw new IllegalArgumentException("パスワードは8文字〜20文字で入力してください。");
		}

		if (!password.matches("^[A-Za-z0-9!@#$%^&*()_+=\\-{}\\[\\]:;\"'<>,.?/]+$")) {
			throw new IllegalArgumentException("パスワードは英大文字、英小文字、数字または記号のみで入力してください。");
		}
	}
}
