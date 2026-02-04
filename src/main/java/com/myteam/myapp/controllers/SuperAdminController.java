package com.myteam.myapp.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.enums.Role;
import com.myteam.myapp.service.LoginService;

import jakarta.servlet.http.HttpSession;

@Controller
public class SuperAdminController {

	private final LoginService loginService;

	public SuperAdminController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/super-admin/top")
	public String superAdminTop(HttpSession session) {

		User loginUser = (User) session.getAttribute("loginUser");

		loginService.checkRole(loginUser, Role.SUPERADMIN);

		return "superadmin/super-admin";
	}
}
