package com.myteam.myapp.controllers.auth;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myteam.myapp.services.auth.PasswordResetService;
import com.myteam.myapp.services.auth.SendPasswordResetMailService;

import lombok.RequiredArgsConstructor;
@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final SendPasswordResetMailService sendPasswordResetMailservice;
    private final PasswordResetService passwordResetService;

    
    @GetMapping("/email")
    public String showEmailForm() {
      
    	return "auth/email";
    }
    @GetMapping("/login")
    public String showLoginlForm() {
        return "auth/login";
    }
    
    @PostMapping("/email")
    public String send(@RequestParam("email") String email,
                       Model model) {
        try {
            sendPasswordResetMailservice.authenticate(email);
            model.addAttribute("mailSent", true);
            model.addAttribute("email", email);

        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("mailSent", false);
        }

        return "auth/email";
    }

    @GetMapping("/password")
    public String showPasswordForm(@RequestParam String token,
                                   Model model) {

        try {
            passwordResetService.validateToken(token);
            model.addAttribute("token", token);
            model.addAttribute("valid", true);
        } catch (IllegalArgumentException | IllegalStateException e) {
            model.addAttribute("errorMessage", "Error: " + e.getMessage());
        }

        return "auth/password";
    }

    @PostMapping("/password")
    public String resetPassword(@RequestParam String token,
                                @RequestParam String newPassword,
                                @RequestParam String confirmPassword,
                                RedirectAttributes redirectAttributes,
                                Model model) {

        if (newPassword == null || !newPassword.equals(confirmPassword)) {
            model.addAttribute("errorMessage", "パスワードが一致しません。");
            model.addAttribute("token", token);
            return "auth/password";
        }

        try {
            passwordResetService.resetPassword(token, newPassword);

          
            redirectAttributes.addFlashAttribute("resetSuccess",
                    "パスワードが更新されました。");

            return "redirect:/auth/login";

        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("token", token);
            return "auth/password";
        }
    }
}