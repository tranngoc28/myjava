package com.myteam.myapp.handler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myteam.myapp.exception.BusinessException;

@ControllerAdvice
public class GlobalExceptionHandler {

	// 403 (Business)
	@ExceptionHandler(BusinessException.class)
	public String handleBusiness(BusinessException e,
			RedirectAttributes redirectAttributes,
			Model model) {
		// その画面表示
		if (e.getErrorType() == BusinessException.ErrorType.SCREEN) {

			model.addAttribute("error", e.getMessage());

			return e.getViewName();
		}//redirect
		if (e.getErrorType() == BusinessException.ErrorType.PAGE) {

			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
			return "redirect:/" + e.getViewName();
		}
		//error.html に表示
		model.addAttribute("status", 403);
		model.addAttribute("message", e.getMessage());
		return "error";
	}

}