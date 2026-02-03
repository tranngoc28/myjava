package com.myteam.myapp.controllers.auth;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.services.auth.PasswordResetService;
import com.myteam.myapp.services.auth.SendPasswordResetMailService;

@RestController // Chuyển sang Rest để trả về data thay vì tìm file .html
@RequestMapping("/auth")
public class AuthController {

	private final SendPasswordResetMailService sendPasswordResetMailservice;
	private final PasswordResetService passwordResetService;

	public AuthController(SendPasswordResetMailService sendPasswordResetMailservice,
			PasswordResetService passwordResetService) {
		this.sendPasswordResetMailservice = sendPasswordResetMailservice;
		this.passwordResetService = passwordResetService;
	}

	// 1. Gửi mail: Lấy email từ JSON body
	@PostMapping("/email")
	public String send(@RequestBody Map<String, String> body) {
		String email = body.get("email"); // Giữ nguyên tên biến 'email'
		try {
			sendPasswordResetMailservice.authenticate(email);
			return "Mail sent to: " + email;
		} catch (IllegalArgumentException e) {
			return "Error: " + e.getMessage();
		}
	}

	// 2. Validate Token
	@GetMapping("/password")
	public String showPasswordForm(@RequestParam String token) {
		System.out.println("=== /password endpoint HIT ===");
		System.out.println("token from request = " + token);
		try {
			passwordResetService.validateToken(token);
			return "Token valid: " + token;
		} catch (IllegalArgumentException | IllegalStateException e) {
			return "Error: " + e.getMessage();
		}
	}

	// 3. Reset Password: Lấy 3 biến từ JSON body
	@PostMapping("/password")
	public String resetPassword(@RequestBody Map<String, String> body) {
		// Giữ nguyên toàn bộ tên biến cũ của bạn
		String token = body.get("token");
		String newPassword = body.get("newPassword");
		String confirmPassword = body.get("confirmPassword");

		System.out.println("=== POST /password ===");
		System.out.println("token = " + token);
		System.out.println("newPassword = " + newPassword);
		System.out.println("confirmPassword = " + confirmPassword);

		if (newPassword == null || !newPassword.equals(confirmPassword)) {
			return "パスワードが一致しません。";
		}

		try {
			passwordResetService.resetPassword(token, newPassword);
			return "パスワードが更新されました。";
		} catch (Exception e) {
			return "Error: " + e.getMessage();
		}
	}
}