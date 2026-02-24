package com.myteam.myapp.controllers.auth;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;

@Controller
public class AuthController {

	@GetMapping("/login")
	public String showLogin(LoginForm form) {
		return "login";
	}

	@PostMapping("/login")
	public String login(
			@Valid @ModelAttribute LoginForm form,
			BindingResult bindingResult) {

		if (bindingResult.hasErrors()) {
			return "login";
		}

		return "forward:/login-process";
	}

}
