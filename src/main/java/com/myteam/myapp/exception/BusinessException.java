package com.myteam.myapp.exception;

public class BusinessException extends RuntimeException {

	public BusinessException(String message) {
		super(message);
	}
}

//File này đại diện cho tất cả lỗi nghiệp vụ

//403 (không có quyền)
//
//nghiệp vụ sai
//
//rule vi phạm