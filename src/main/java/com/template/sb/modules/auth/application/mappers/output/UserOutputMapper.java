package com.template.sb.modules.auth.application.mappers.output;

import com.template.sb.modules.auth.application.dto.output.AuthInfoDto;
import com.template.sb.modules.auth.application.dto.output.AuthResponseDto;
import com.template.sb.modules.auth.domain.model.UserModel;

public class UserOutputMapper {

    public static AuthResponseDto withMessage(String message, UserModel userModel) {
        AuthInfoDto authInfoDto = new AuthInfoDto(
            userModel.getId(),
            userModel.getFullName(),
            userModel.getRole(),
            userModel.getUsername(),
            userModel.getPhoneNumber(),
            userModel.getAuthProvider(),
            userModel.getEmail(),
            userModel.isConfirmed()
        );
        return new AuthResponseDto(message, authInfoDto);
    }

}
