package com.Self.StartUp.Exception;

import org.springframework.http.HttpStatus;

public class ShopTableException extends RuntimeException {
    private final HttpStatus status;

    public ShopTableException(String msg, HttpStatus status) {
        super(msg);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
