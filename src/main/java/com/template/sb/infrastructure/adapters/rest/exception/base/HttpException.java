package com.template.sb.infrastructure.adapters.rest.exception.base;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class HttpException extends ResponseStatusException {
    private final String code;

    public HttpException(HttpStatus status, String message, String code) {
        super(status, message);
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
