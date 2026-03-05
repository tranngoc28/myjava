package com.myteam.myapp.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.myteam.myapp.services.security.CustomUserDetails;

@ControllerAdvice
public class GlobalModelAttribute {

	@ModelAttribute("username")
	public String username() {

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    if (authentication == null) {
	        return "";
	    }

	    Object principal = authentication.getPrincipal();

	    if (principal instanceof CustomUserDetails user) {
	        return user.getDisplayName();
	    }

	    return "";
	}
}