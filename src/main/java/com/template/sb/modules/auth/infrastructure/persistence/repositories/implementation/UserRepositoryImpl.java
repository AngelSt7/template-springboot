package com.template.sb.modules.auth.infrastructure.persistence.repositories.implementation;

import org.springframework.stereotype.Repository;

import com.template.sb.modules.auth.domain.ports.repository.AuthRepositoryPort;
import com.template.sb.modules.auth.infrastructure.persistence.repositories.jpa.JpaUserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements AuthRepositoryPort {

    private final JpaUserRepository jpaAuthRepository;

    // @Override
    // TODO: Implementar métodos del port

}
