package com.myteam.myapp.controllers.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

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

    @PostMapping("/create")
    public String createAdmin(User user, Model model) {

        User created = adminAccountService.createAdmin(user);

        model.addAttribute("message", "管理者アカウントが正常に作成されました。");
        model.addAttribute("user", created);
        model.addAttribute("allAdmins", adminAccountService.getAllAdmins());

        return "admin/list";
    }

    @PostMapping("/update/{user_id}")
    public String updateAdmin(@PathVariable("user_id") Integer userId,
                              User updatedUser,
                              Model model) {

        User updated = adminAccountService.updateAdmin(userId, updatedUser);

        model.addAttribute("message", "管理者アカウントが更新されました。");
        model.addAttribute("user", updated);
        model.addAttribute("allAdmins", adminAccountService.getAllAdmins());

        return "admin/list";
    }

    @PostMapping("/delete/{user_id}")
    public String deleteAdmin(@PathVariable("user_id") Integer userId,
                              Model model) {

        adminAccountService.deleteAdmin(userId);

        model.addAttribute("message", "削除しました。");
        model.addAttribute("allAdmins", adminAccountService.getAllAdmins());

        return "admin/list";
    }
}