package com.template.sb.modules.auth.application.dto.input;

import com.template.sb.modules.auth.domain.enums.AuthProviderEnum;
import com.template.sb.modules.auth.domain.enums.RolesEnum;
import com.template.sb.shared.validation.enums.ValueOfEnum;
import com.template.sb.shared.validation.password.PasswordsMatch;
import com.template.sb.shared.validation.phone.ValidPhoneNumber;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@PasswordsMatch
public class CreateAccountDto {

    @NotBlank
    private String fullName;

    @NotBlank
    @ValueOfEnum(enumClass = RolesEnum.class, message = "El rol debe ser USER, ADMIN o SUPPORT")
    private String role;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9_.-]{3,20}$", message = "El nombre de usuario debe tener entre 3 y 20 caracteres y solo puede contener letras, números, guiones bajos, puntos y guiones")
    private String username;

    @NotBlank
    @ValidPhoneNumber
    private String phoneNumber;

    @NotBlank
    @ValueOfEnum(enumClass = AuthProviderEnum.class, message = "El proveedor debe ser LOCAL, GOOGLE, FACEBOOK o GITHUB")
    private String authProvider;

    @Email
    private String email;

    @NotBlank
    @Size(min = 8, max = 32)
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.,;#+-]).{8,}$",
        message = "La contraseña debe tener al menos una letra mayúscula, una letra minúscula, un número y un carácter especial"
    )
    private String password;

    @NotBlank
    @Size(min = 8, max = 32)
    @Pattern(
        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.,;#+-]).{8,}$",
        message = "La contraseña debe tener al menos una letra mayúscula, una letra minúscula, un número y un carácter especial"
    )
    private String repeatPassword;
}
