package com.template.sb.modules.auth.infrastructure.web.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.template.sb.modules.auth.application.dto.input.CreateAccountDto;
import com.template.sb.modules.auth.application.dto.output.AuthResponseDto;
import com.template.sb.modules.auth.application.useCases.CreateAccountUseCase;

import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("auth") 
@RequiredArgsConstructor
public class AuthController {

    private final CreateAccountUseCase createUserUseCase;

    @PostMapping("/login")
    public AuthResponseDto postMethodName(@RequestBody CreateAccountDto dto) {
        return this.createUserUseCase.execute(dto);
    }

    @GetMapping("/prueba")
    public Map<String, String> getMethodName() {
        // this.createUserUseCase.execute();
        Map<String, String> params = new HashMap<>();
        params.put("key", "value");
        return params;
    }
    

}
