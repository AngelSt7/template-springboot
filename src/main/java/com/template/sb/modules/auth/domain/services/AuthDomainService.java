package com.template.sb.modules.auth.domain.services;

import org.springframework.stereotype.Service;

import com.template.sb.modules.auth.domain.model.UserModel;
import com.template.sb.modules.auth.domain.ports.repository.AuthRepositoryPort;
import com.template.sb.modules.auth.domain.ports.service.PasswordHasherPort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthDomainService {

    private final AuthRepositoryPort authRepositoryPort;
    private final PasswordHasherPort passwordHasherPort;

    public UserModel create(UserModel userModel) {
        String passwordHash = this.passwordHasherPort.hash(userModel.getPassword());
        userModel.setPassword(passwordHash);
        return this.authRepositoryPort.save(userModel);
    }

}
