package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class CustomException extends HttpException {
    public CustomException(HttpStatus status, String message, String code) {
        super(status, message, code = "CUSTOM_ERROR");
    }
}
