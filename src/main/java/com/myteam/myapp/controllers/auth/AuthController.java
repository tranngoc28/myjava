package com.myteam.myapp.controllers.auth;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myteam.myapp.services.auth.PasswordResetService;
import com.myteam.myapp.services.auth.SendPasswordResetMailService;

@Controller
@RequestMapping("/auth")
public class AuthController {

	private final SendPasswordResetMailService sendPasswordResetMailservice;
	private final PasswordResetService passwordResetService;

	public AuthController(SendPasswordResetMailService sendPasswordResetMailservice,
			PasswordResetService passwordResetService

	) {
		this.sendPasswordResetMailservice = sendPasswordResetMailservice;
		this.passwordResetService = passwordResetService;

	}

	//mail
	@GetMapping("/email")

	public String showForm(Model model) {
		model.addAttribute("mailSent", false);
		return "email";
	}

	@PostMapping("/email")
	public String send(@RequestParam String email, Model model) {

		try {
			sendPasswordResetMailservice.authenticate(email);
			model.addAttribute("mailSent", true);
			model.addAttribute("email", email);
		} catch (IllegalArgumentException e) {
			model.addAttribute("mailSent", false);
			model.addAttribute("errorMessage", e.getMessage());
		}

		return "email";
	}

	//set password
	@GetMapping("/password")
	public String showPasswordForm(@RequestParam String token, Model model) {
		//		System.out.println("=== /password endpoint HIT ===");
		//		System.out.println("token from request = " + token);
		try {
			passwordResetService.validateToken(token);
			model.addAttribute("token", token);
			return "password";
		} catch (IllegalArgumentException | IllegalStateException e) {

			model.addAttribute("errorMessage", e.getMessage());
			return "password-expired";
		}
	}

	@PostMapping("/password")
	public String resetPassword(
			@RequestParam String token,
			@RequestParam String newPassword,
			@RequestParam String confirmPassword,
			Model model) {

		if (!newPassword.equals(confirmPassword)) {
			model.addAttribute("errorMessage", "パスワードが一致しません。");
			model.addAttribute("token", token);
			return "password";
		}

		try {
			passwordResetService.resetPassword(token, newPassword);
			model.addAttribute("message", "パスワードが更新されました。");
			return "login";
		} catch (Exception e) {
			model.addAttribute("errorMessage", e.getMessage());
			model.addAttribute("token", token);
			return "password";
		}
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "login";
	}

}