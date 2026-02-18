package com.myteam.myapp.exception;

public class BusinessException extends RuntimeException {
	// chia là 2 cách hiển thị lỗi 
	public enum ErrorType {
		SCREEN, PAGE
	}

	private final ErrorType errorType; // hiển thị liẻu gì
	private final String viewName; //trả về file nào

	public BusinessException(String message, ErrorType errorType, String viewName) {
		super(message);
		this.errorType = errorType;
		this.viewName = viewName;
	}
	//khi viết
	//	throw new BusinessException("メールは既に存在します。",
	//            ErrorType.SCREEN,
	//            "user-create");
	//Constructor này sẽ:
	//Lưu message vào RuntimeException (super(message))
	//Lưu errorType
	//Lưu viewName
	// →để sau này gọi   e.getMessage()   → lấy message từ đây.

	public ErrorType getErrorType() {
		return errorType;
	}

	//Dùng để GlobalExceptionHandler lấy loại lỗi.
	public String getViewName() {
		return viewName;
	}
	//Dùng để GlobalExceptionHandler biết trả về view nào.
}