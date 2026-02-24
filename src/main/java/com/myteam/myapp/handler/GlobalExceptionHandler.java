package com.myteam.myapp.handler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.exception.BusinessException.ErrorType;

@ControllerAdvice
public class GlobalExceptionHandler {

	//	// 404　Spring Bootに任せ
	//	@ExceptionHandler(NoResourceFoundException.class)
	//	@ResponseStatus(HttpStatus.NOT_FOUND)
	//	public String handle404(NoResourceFoundException e, Model model) {
	//		model.addAttribute("message", "ページが見つかりません。");
	//		return "error";
	//	}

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
	//その画面に表示する場合、参考しよう。
	// Serviceにおいて
	//	if (emailExists) {
	//    throw new BusinessException(
	//            "メールは既に存在します。",
	//            ErrorType.SCREEN,
	//            "user-create"			//user-create.html 例として
	//        );
	//    }
	//	
	//	trong user-create.htmlには必ず書く
	//	<div th:if="${error}" th:text="${error}"></div>
	//	

	//	// 500 (System)　Spring Bootに任せ
	//	@ExceptionHandler(Exception.class)
	//	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	//	public String handle500(Exception e, Model model) {
	//
	//		model.addAttribute("message",
	//				"システムエラーが発生しました。しばらくしてから再度お試しください。");
	//
	//		return "error";
	//	}
}