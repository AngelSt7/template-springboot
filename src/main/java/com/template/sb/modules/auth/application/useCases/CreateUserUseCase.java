package com.template.sb.modules.auth.application.useCases;

import org.springframework.stereotype.Service;

import com.template.sb.modules.auth.domain.services.AuthDomainService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final AuthDomainService authDomainService;

    public void execute() {
        System.out.println("CreateUserUseCase executed");
    }

}
