package com.template.sb.shared.validation.password;

import com.template.sb.modules.auth.application.dto.input.CreateAccountDto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordsMatchValidator implements ConstraintValidator<PasswordsMatch, CreateAccountDto> {

    @Override
    public boolean isValid(CreateAccountDto dto, ConstraintValidatorContext ctx) {
        if (dto.getPassword() == null || dto.getRepeatPassword() == null) {
            return false;
        }
        return dto.getPassword().equals(dto.getRepeatPassword());
    }
}
