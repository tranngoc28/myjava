package com.myteam.myapp.controllers.auth;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.services.auth.SendPasswordResetMailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

	private final SendPasswordResetMailService sendPasswordResetMailservice;


	@PostMapping("/email")
	public String send(@RequestBody Map<String, String> body) {// @RequestBodyの代わりに、@RequestParam編集
		String email = body.get("email");
		try {
			sendPasswordResetMailservice.authenticate(email);

			return "Mail sent to: " + email;
			//return new RedirectView
		} catch (IllegalArgumentException e) {
			return "Error: " + e.getMessage();
		}
	}

	
}