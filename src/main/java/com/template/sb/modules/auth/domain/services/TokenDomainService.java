package com.template.sb.modules.auth.domain.services;

import java.util.Random;

import org.springframework.stereotype.Service;

import com.template.sb.modules.auth.domain.model.TokenModel;
import com.template.sb.modules.auth.domain.ports.repository.TokenRepositoryPort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenDomainService {

    private final TokenRepositoryPort tokenRepositoryPort;

    public TokenModel create(TokenModel tokenModel) {
        return this.tokenRepositoryPort.save(tokenModel);
    }
    
    public String generateToken() {
        Random random = new Random();
        int code = random.nextInt(900000) + 100000;
        return String.valueOf(code);
    }

}
