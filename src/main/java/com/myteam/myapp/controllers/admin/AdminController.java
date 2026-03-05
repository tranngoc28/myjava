package com.myteam.myapp.controllers.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.services.admin.AdminAccountService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

	private final AdminAccountService adminAccountService;

	@GetMapping("/all")
	public String getAllAdmins(Model model) {

		List<User> users = adminAccountService.getAllAdmins();
		model.addAttribute("allAdmins", users);

		return "admin/list";
	}

	@GetMapping({ "/create", "/update/{user_id}" })
	public String adminForm(
			@PathVariable(value = "user_id", required = false) Integer userId,
			Model model) {

		if (userId != null) {
			User user = adminAccountService.getAdminById(userId);
			model.addAttribute("user", user);
		}

		return "admin/form";
	}

	@PostMapping("/create")
	public String createAdmin(User user,
			RedirectAttributes redirectAttributes,
			Model model) {

		User created = adminAccountService.createAdmin(user);

		redirectAttributes.addFlashAttribute(
	            "successMessage",
	            "管理者アカウントが正常に作成されました。"
	    );

		return "redirect:/admin/all";
	}

	@PostMapping("/update/{user_id}")
	public String updateAdmin(@PathVariable("user_id") Integer userId,
			User updatedUser,
			RedirectAttributes redirectAttributes,
			Model model) {

		User updated = adminAccountService.updateAdmin(userId, updatedUser);

		redirectAttributes.addFlashAttribute(
	            "successMessage",
	            "管理者アカウントが更新されました。"
	    );


		return "redirect:/admin/all";
	}

	@PostMapping("/delete/{user_id}")
	public String deleteAdmin(@PathVariable("user_id") Integer userId,
			RedirectAttributes redirectAttributes,
			Model model) {

		adminAccountService.deleteAdmin(userId);

		redirectAttributes.addFlashAttribute(
	            "successMessage",
	            "削除しました。"
	    );

		return "redirect:/admin/all";
	}
}