package com.template.sb.modules.auth.domain.ports.repository;

import com.template.sb.modules.auth.domain.model.UserModel;

public interface AuthRepositoryPort {
    UserModel save(UserModel userModel);
}