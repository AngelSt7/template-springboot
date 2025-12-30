package com.template.sb.modules.auth.infrastructure.persistence.repositories.implementation;

import org.springframework.stereotype.Repository;

import com.template.sb.modules.auth.domain.model.UserModel;
import com.template.sb.modules.auth.domain.ports.repository.AuthRepositoryPort;
import com.template.sb.modules.auth.infrastructure.persistence.entities.UserEntity;
import com.template.sb.modules.auth.infrastructure.persistence.mappers.UserEntityMapper;
import com.template.sb.modules.auth.infrastructure.persistence.repositories.jpa.JpaUserRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements AuthRepositoryPort {

    private final JpaUserRepository jpaAuthRepository;

    @Override
    public UserModel save(UserModel userModel) {
        UserEntity userEntity = UserEntityMapper.fromModelToEntity(userModel);
        this.jpaAuthRepository.save(userEntity);
        return UserEntityMapper.fromEntityToModel(userEntity);
    }


}
