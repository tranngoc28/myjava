package com.myteam.myapp.handler;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.myteam.myapp.exception.BusinessException;
import com.myteam.myapp.exception.BusinessException.ErrorType;

@ControllerAdvice //nghĩa là Bắt tất cả exception từ mọi Controller. Spring sẽ tìm method @ExceptionHandler
public class GlobalExceptionHandler {

	//LOẠI BỎ VÌ TỪ SPRING BOOT 3 CÓ CƠ CHẾ TỰ XỬ LÝ 404
	//	// 404
	//	@ExceptionHandler(NoResourceFoundException.class)
	//	@ResponseStatus(HttpStatus.NOT_FOUND)
	//	public String handle404(NoResourceFoundException e, Model model) {
	//		model.addAttribute("message", "ページが見つかりません。");
	//		return "error";
	//	}
	// LUỒNG MỚI SẼ LÀ 404→Spring Boot→${status}=404（error.html）

	// 403 (Business)
	@ExceptionHandler(BusinessException.class)
	public String handleBusiness(BusinessException e, Model model) {
		// có 2 cách hiện lỗi liên quan business , CÁCH 1: hiện lên màn hình 
		if (e.getErrorType() == ErrorType.SCREEN) {
			model.addAttribute("error", e.getMessage());
			return e.getViewName();
		}
		//CÁCH 2: trả về trang error.html 
		model.addAttribute("status", 403);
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

	//LOẠI BỎ CHUYỂN SANG XỬ LÝ Ở SecurityConfig vì xảy ra trong Security Filter
	//	@ExceptionHandler(AccessDeniedException.class)
	//	@ResponseStatus(HttpStatus.FORBIDDEN)
	//	public String handleAccessDenied(Model model) {
	//		model.addAttribute("message", "アクセス権限がありません。");
	//		return "error";
	//	}
	////LOẠI BỎ VÌ TỪ SPRING BOOT 3 CÓ CƠ CHẾ TỰ XỬ LÝ 500
	//	// 500 (System)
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