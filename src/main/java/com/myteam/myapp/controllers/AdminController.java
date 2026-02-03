package com.myteam.myapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

	private final LoginService loginService;

	public AdminController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/admin/top")
	public String adminPage(HttpSession session) {

		// 1. Lấy user đã login từ session
		User loginUser = (User) session.getAttribute("loginUser");

		// 2. CHECK 403 Ở ĐÂY
		loginService.checkAdmin(loginUser);

		// 3. OK → vào màn admin
		return "admin/top"; //sẽ tạo admin/top.html sau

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
}
