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
			@Valid @ModelAttribute LoginForm form, //Đoạn này check validate ở LoginForm　
			BindingResult bindingResult) {

		if (bindingResult.hasErrors()) { //nếu có lỗi return login
			return "login";
		}

		return "forward:/login-process"; //forward là chuyển nội dung trong sever không ra ngoài browser
	}

}
