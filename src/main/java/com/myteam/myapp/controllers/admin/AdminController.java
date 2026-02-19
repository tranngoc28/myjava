package com.myteam.myapp.controllers.admin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myteam.myapp.entity.User;
import com.myteam.myapp.services.admin.AdminAccountService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {

	private final AdminAccountService adminAccountService;

	@GetMapping("/all")
	public List<User> getAllAdmins() {
		//System.out.println("=== /password endpoint HIT ===" + getAllAdmins());
		return adminAccountService.getAllAdmins();
	}

	@PostMapping("/create")
	public Map<String, Object> createAdmin(@RequestBody User user) {
		User created = adminAccountService.createAdmin(user);

		Map<String, Object> response = new HashMap<>();
		response.put("message", "管理者アカウントが正常に作成されました。");
		response.put("user", created);
		response.put("allAdmins", adminAccountService.getAllAdmins());

		return response;
	}

	@PutMapping("/update/{user_id}")
	public Map<String, Object> updateAdmin(@PathVariable("user_id") Integer userId, @RequestBody User updatedUser) {
		User updated = adminAccountService.updateAdmin(userId, updatedUser);
		Map<String, Object> response = new HashMap<>();
		response.put("message", "管理者アカウントが更新されました。");
		response.put("user", updated);
		response.put("allAdmins", adminAccountService.getAllAdmins());
		//		return adminAccountService.updateAdmin(id, updatedUser);
		return response;
	}

	@DeleteMapping("/delete/{user_id}")
	public String deleteAdmin(@PathVariable("user_id") Integer userId) {

		adminAccountService.deleteAdmin(userId);

		return "削除しました。";
	}
}