package com.template.sb.modules.auth.application.mappers.input;

import java.time.OffsetDateTime;
import java.util.UUID;

import com.template.sb.modules.auth.domain.model.TokenModel;

public class TokenInputMapper {
    
    public static TokenModel fromCreateToModel(UUID userId, String token) {
        OffsetDateTime now = OffsetDateTime.now();
        return TokenModel.builder()
            .token(token)
            .userId(userId)
            .createdAt(now)
            .expiresAt(now.plusMinutes(15))
            .build();
    }

}
