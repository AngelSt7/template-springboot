package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class NotFoundException extends HttpException {
    public NotFoundException(String message, String code) {
        super(HttpStatus.NOT_FOUND, message, code);
    }
}