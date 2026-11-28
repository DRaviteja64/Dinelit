package com.Self.StartUp.Exception;

import org.springframework.http.HttpStatus;

public class ShopException extends RuntimeException{

	private HttpStatus status;

	public ShopException(String msg) {
		super(msg);
	}
	
	public HttpStatus getStatus() {
        return status;
    }
}
