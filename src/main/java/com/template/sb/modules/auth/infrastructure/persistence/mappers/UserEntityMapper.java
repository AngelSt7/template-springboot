package com.template.sb.modules.auth.infrastructure.persistence.mappers;

import com.template.sb.modules.auth.domain.model.UserModel;
import com.template.sb.modules.auth.infrastructure.persistence.entities.UserEntity;

public class UserEntityMapper {

    public static UserEntity fromModelToEntity(UserModel userModel) {
        return UserEntity.builder()
            .id(userModel.getId())
            .fullName(userModel.getFullName())
            .role(userModel.getRole())
            .username(userModel.getUsername())
            .phoneNumber(userModel.getPhoneNumber())
            .authProvider(userModel.getAuthProvider())
            .email(userModel.getEmail())
            .password(userModel.getPassword())
            .build();
    }

    public static UserModel fromEntityToModel(UserEntity userEntity) {
        return UserModel.builder()
            .id(userEntity.getId())
            .fullName(userEntity.getFullName())
            .role(userEntity.getRole())
            .username(userEntity.getUsername())
            .phoneNumber(userEntity.getPhoneNumber())
            .authProvider(userEntity.getAuthProvider())
            .email(userEntity.getEmail())
            .password(userEntity.getPassword())
            .confirmed(userEntity.isConfirmed())
            .build();
    }

}
