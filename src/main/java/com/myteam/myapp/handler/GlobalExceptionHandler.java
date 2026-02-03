package com.myteam.myapp.handler;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.myteam.myapp.exception.BusinessException;

@ControllerAdvice
public class GlobalExceptionHandler {

	// 404
	@ExceptionHandler(NoResourceFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handle404(NoResourceFoundException e, Model model) {
		model.addAttribute("message", "ページが見つかりません。");
		return "error";
	}

	// 403 (Business)
	@ExceptionHandler(BusinessException.class)
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public String handle403(BusinessException e, Model model) {
		model.addAttribute("message", e.getMessage());
		return "error";
	}

	// 500 (System)
	@ExceptionHandler(Exception.class)
	public String handle500(Exception e, Model model) {
		model.addAttribute(
				"message",
				"システムエラーが発生しました。しばらくしてから再度お試しください。");
		return "error";
	}
}
