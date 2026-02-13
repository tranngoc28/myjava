package com.myteam.myapp.handler;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.exception.BusinessException.ErrorType;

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
	public String handleBusiness(BusinessException e, Model model) {

		if (e.getErrorType() == ErrorType.SCREEN) {
			model.addAttribute("error", e.getMessage());
			return e.getViewName();
		}

		model.addAttribute("message", e.getMessage());
		return "error";
	}
	// Khi muốn ném lỗi 403 ra màn hình, hãy tham khảo:	
	//	trong Service hãy viết
	//	if (emailExists) {
	//    throw new BusinessException(
	//            "メールは既に存在します。",
	//            ErrorType.SCREEN,
	//            "user-create"			//user-create.html là view name mà Controller sẽ return.
	//        );
	//    }
	//	
	//	trong user-create.html phải có
	//	<div th:if="${error}" th:text="${error}"></div>
	//	

	// 500 (System)
	@ExceptionHandler(Exception.class)
	public String handle500(Exception e, Model model) {
		if (model.getAttribute("message") == null) {
			model.addAttribute("message",
					"システムエラーが発生しました。しばらくしてから再度お試しください。");
		}
		return "error";
	}
}