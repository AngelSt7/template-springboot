package com.template.sb.infrastructure.adapters.rest.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Service;

import com.template.sb.infrastructure.adapters.rest.exception.ForbiddenException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

@Service
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {

        ForbiddenException exception = new ForbiddenException("Acceso no autorizado", "FORBIDDEN");

        response.setStatus(exception.getStatusCode().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        Map<String, Object> body = new HashMap<>();
        int statusValue = exception.getStatusCode().value();
        HttpStatus resolved = HttpStatus.resolve(statusValue);
        body.put("statusCode", statusValue);
        body.put("error", resolved != null ? resolved.getReasonPhrase() : "");
        body.put("code", exception.getCode());
        body.put("message", exception.getReason());
        body.put("path", request.getServletPath());
        body.put("path", request.getServletPath());

        new ObjectMapper().writeValue(response.getOutputStream(), body);
    }
}
