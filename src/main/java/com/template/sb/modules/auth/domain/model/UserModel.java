
package com.template.sb.modules.auth.domain.model;

import java.util.UUID;

import com.template.sb.modules.auth.domain.enums.AuthProviderEnum;
import com.template.sb.modules.auth.domain.enums.RolesEnum;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserModel {

    private UUID id;
    private String fullName;

    @Builder.Default
    private RolesEnum role = RolesEnum.USER;
    
    private String username;
    private String phoneNumber;
    private AuthProviderEnum authProvider;
    private String email;

    @Builder.Default
    private boolean confirmed = false;
    private String password;

}
