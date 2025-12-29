package com.template.sb.modules.auth.infrastructure.web.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.template.sb.modules.auth.application.useCases.CreateUserUseCase;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("auth") 
@RequiredArgsConstructor
public class AuthController {

    private final CreateUserUseCase createUserUseCase;

    @GetMapping("/prueba")
    public Map<String, String> getMethodName() {
        this.createUserUseCase.execute();
        Map<String, String> params = new HashMap<>();
        params.put("key", "value");
        return params;
    }
    

}
