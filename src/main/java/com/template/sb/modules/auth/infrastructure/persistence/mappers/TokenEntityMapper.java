package com.template.sb.modules.auth.infrastructure.persistence.mappers;

import com.template.sb.modules.auth.domain.model.TokenModel;
import com.template.sb.modules.auth.infrastructure.persistence.entities.TokenEntity;

public class TokenEntityMapper {
    
    public static TokenEntity fromModelToEntity(TokenModel tokenModel) {
        return TokenEntity.builder()
            .token(tokenModel.getToken())
            .userId(tokenModel.getUserId())
            .createdAt(tokenModel.getCreatedAt())
            .expiresAt(tokenModel.getExpiresAt())
            .build();
    }

    public static TokenModel fromEntityToModel(TokenEntity tokenEntity) {
        return TokenModel.builder()
            .token(tokenEntity.getToken())
            .userId(tokenEntity.getUserId())
            .createdAt(tokenEntity.getCreatedAt())
            .expiresAt(tokenEntity.getExpiresAt())
            .build();
    }

}
