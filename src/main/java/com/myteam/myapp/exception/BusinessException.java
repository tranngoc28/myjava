package com.myteam.myapp.exception;

public class BusinessException extends RuntimeException {

	public enum ErrorType {
		SCREEN, PAGE
	}

	private final ErrorType errorType;
	private final String viewName;

	public BusinessException(String message, ErrorType errorType, String viewName) {
		super(message);
		this.errorType = errorType;
		this.viewName = viewName;
	}

	public ErrorType getErrorType() {
		return errorType;
	}

	public String getViewName() {
		return viewName;
	}

}