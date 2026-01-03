package com.order_service.exception;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(String s) {
    }

    public String UserNotFoundException(String message) {
        return message;
    }
}
