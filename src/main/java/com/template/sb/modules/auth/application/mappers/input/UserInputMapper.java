package com.template.sb.modules.auth.application.mappers.input;

import com.template.sb.modules.auth.application.dto.input.CreateAccountDto;
import com.template.sb.modules.auth.domain.enums.AuthProviderEnum;
import com.template.sb.modules.auth.domain.enums.RolesEnum;
import com.template.sb.modules.auth.domain.model.UserModel;

public class UserInputMapper {

    public static UserModel fromCreateToModel(CreateAccountDto dto) {
        return UserModel.builder()
                .fullName(dto.getFullName())
                .role(RolesEnum.valueOf(dto.getRole()))
                .username(dto.getUsername())
                .phoneNumber(dto.getPhoneNumber())
                .authProvider(AuthProviderEnum.valueOf(dto.getAuthProvider()))
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();
    }



}
