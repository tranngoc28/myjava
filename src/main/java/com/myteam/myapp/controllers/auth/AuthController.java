package com.myteam.myapp.controllers.auth;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.myteam.myapp.services.auth.SendPasswordResetMailService;

@Controller
@RequestMapping("/email")
public class AuthController {

    private final SendPasswordResetMailService service;

    public AuthController(SendPasswordResetMailService service) {
        this.service = service;
    }
    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("mailSent", false);
        return "email";
    }

    @PostMapping
    public String send(@RequestParam String email, Model model) {

    	 try {
             service.authenticate(email);
             model.addAttribute("mailSent", true);
         } catch (IllegalArgumentException e) {
        	 model.addAttribute("mailSent", false);
             model.addAttribute("errorMessage", e.getMessage());
         }

        
        return "email";
    }
}

