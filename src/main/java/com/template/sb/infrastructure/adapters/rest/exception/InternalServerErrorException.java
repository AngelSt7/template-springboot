package com.template.sb.infrastructure.adapters.rest.exception;

import org.springframework.http.HttpStatus;

import com.template.sb.infrastructure.adapters.rest.exception.base.HttpException;

public class InternalServerErrorException extends HttpException {
    public InternalServerErrorException(String message, String code) {
        super(HttpStatus.INTERNAL_SERVER_ERROR, message, code);
    }
}
