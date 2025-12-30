package com.template.sb.modules.auth.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class TokenModel {
    private UUID userId;
    private String token;
    
    private OffsetDateTime createdAt;
    private OffsetDateTime expiresAt;
}
