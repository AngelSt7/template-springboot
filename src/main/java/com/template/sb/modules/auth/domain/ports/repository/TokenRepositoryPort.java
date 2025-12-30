package com.template.sb.modules.auth.domain.ports.repository;

import com.template.sb.modules.auth.domain.model.TokenModel;

public interface TokenRepositoryPort {
    TokenModel save(TokenModel userModel);
}
