package com.myteam.myapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.enums.Role;
import com.myteam.myapp.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private final LoginService loginService;

	public AdminController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/top")
	public String adminPage(HttpSession session) {
		// 1. Lấy user đã login từ session
		User loginUser = (User) session.getAttribute("loginUser");
		// 2. CHECK ROLE 403 Ở ĐÂY
		loginService.checkRole(loginUser, Role.ADMIN);
		// 3. OK → vào màn admin
		return "admin/top";
	}

	//TEST error 500
	//	@GetMapping("/admin/top")
	//	public String adminPage(HttpSession session) {
	//
	//		User loginUser = (User) session.getAttribute("loginUser");
	//
	//		loginService.checkAdmin(loginUser);
	//
	//		// 🔥 TEST 500
	//		if (true) {
	//			throw new RuntimeException("TEST 500 ERROR");
	//		}
	//
	//		return "admin/top";

}
