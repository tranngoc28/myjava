package com.myteam.myapp.handler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.exception.BusinessException.ErrorType;

@ControllerAdvice
public class GlobalExceptionHandler {

	

	// 403 (Business)
	@ExceptionHandler(BusinessException.class)
	public String handleBusiness(BusinessException e, Model model) {
		// その画面表示
		if (e.getErrorType() == ErrorType.SCREEN) {
			model.addAttribute("error", e.getMessage());
			return e.getViewName();
		}
		//error.html に表示
		model.addAttribute("status", 403);
		model.addAttribute("message", e.getMessage());
		return "error";
	}
	
}