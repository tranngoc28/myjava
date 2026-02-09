package com.myteam.myapp.controllers.auth;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.service.login.LoginParam;
import com.myteam.myapp.service.login.LoginService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

	private final LoginService loginService;

	public AuthController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/login")
	public String ShowLogin() {
		return "login";

	}

	@PostMapping("/login")
	public String login(
			@RequestParam String email,
			@RequestParam String password,
			HttpServletRequest request,
			Model model) {

		try {
			// 1. Call service
			LoginParam param = new LoginParam(email, password);
			User user = loginService.authenticate(param);

			// 2. セッション生成
			HttpSession session = request.getSession(true);

			// (user_id / role có thể giữ hoặc bỏ)
			session.setAttribute("loginUser", user);
			//			session.setAttribute("user_id", user.getUserId());
			//			session.setAttribute("role", user.getRole());

			// 3. 権限別遷移（DB role に依存）
			switch (user.getRole()) {
			case SUPERADMIN:
				return "redirect:/super-admin/top";
			case ADMIN:
				return "redirect:/admin/top";
			case USER:
				return "redirect:/home";
			default:
				model.addAttribute("error", "権限が不正です。");
				return "login";
			}

		} catch (IllegalArgumentException e) {
			model.addAttribute("error", e.getMessage());
			return "login";
		}
	}

	//ログアウト処理

	@PostMapping("/logout")
	public String logout(HttpServletRequest request) {

		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}

		return "redirect:/login";
	}
}