package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class BadRequestException extends HttpException {
    public BadRequestException(String message, String code) {
        super(HttpStatus.BAD_REQUEST, message, code);
    }
}