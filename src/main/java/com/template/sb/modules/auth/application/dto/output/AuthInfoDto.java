package com.template.sb.modules.auth.application.dto.output;

import java.util.UUID;

import com.template.sb.modules.auth.domain.enums.AuthProviderEnum;
import com.template.sb.modules.auth.domain.enums.RolesEnum;

public record AuthInfoDto(
    UUID id,
    String fullName,
    RolesEnum role,
    String username,
    String phoneNumber,
    AuthProviderEnum authProvider,
    String email,
    boolean confirmed
) {


}
