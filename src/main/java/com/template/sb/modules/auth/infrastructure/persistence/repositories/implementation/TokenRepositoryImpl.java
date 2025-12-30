package com.template.sb.modules.auth.infrastructure.persistence.repositories.implementation;

import org.springframework.stereotype.Repository;

import com.template.sb.modules.auth.domain.model.TokenModel;
import com.template.sb.modules.auth.domain.ports.repository.TokenRepositoryPort;
import com.template.sb.modules.auth.infrastructure.persistence.entities.TokenEntity;
import com.template.sb.modules.auth.infrastructure.persistence.mappers.TokenEntityMapper;
import com.template.sb.modules.auth.infrastructure.persistence.repositories.jpa.JpaTokenRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class TokenRepositoryImpl implements TokenRepositoryPort {

    private final JpaTokenRepository jpaTokenRepository;

    @Override
    public TokenModel save(TokenModel userModel) {
        TokenEntity tokenEntity = TokenEntityMapper.fromModelToEntity(userModel);
        TokenEntity savedToken = this.jpaTokenRepository.save(tokenEntity);
        return TokenEntityMapper.fromEntityToModel(savedToken);
    }
    
}
