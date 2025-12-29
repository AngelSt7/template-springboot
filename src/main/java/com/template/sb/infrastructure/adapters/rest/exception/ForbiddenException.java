package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class ForbiddenException extends HttpException {
    public ForbiddenException(String message, String code) {
        super(HttpStatus.FORBIDDEN, message, code);
    }
}
