package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class ConflictException extends HttpException {
    public ConflictException(String message, String code) {
        super(HttpStatus.CONFLICT, message, code);
    }
}