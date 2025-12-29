package com.template.sb.modules.auth.domain.services;

import org.springframework.stereotype.Service;

import com.template.sb.modules.auth.domain.ports.repository.AuthRepositoryPort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthDomainService {

    private final AuthRepositoryPort authRepositoryPort;

}
