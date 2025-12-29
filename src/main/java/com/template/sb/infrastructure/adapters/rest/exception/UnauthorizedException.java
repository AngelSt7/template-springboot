package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class UnauthorizedException extends HttpException {
    public UnauthorizedException(String message, String code) {
        super(HttpStatus.UNAUTHORIZED, message, code);
    }
}