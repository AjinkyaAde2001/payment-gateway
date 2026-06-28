package com.razorpay.common.exception;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@SuppressWarnings("serial")
@Getter
public class DuplicateResourceException extends RuntimeException{

    private final String errorCode;

	public String getErrorCode() {
		return errorCode;
	}

	public DuplicateResourceException(String errorCode, @Email @NotNull(message = "Email is required") String s) {
		super();
		this.errorCode = errorCode;
	}


}
