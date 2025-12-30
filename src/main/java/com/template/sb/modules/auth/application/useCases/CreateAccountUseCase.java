package com.template.sb.modules.auth.application.useCases;

import java.util.Map;

import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;

import com.template.sb.modules.auth.application.dto.input.CreateAccountDto;
import com.template.sb.modules.auth.application.dto.output.AuthResponseDto;
import com.template.sb.modules.auth.application.mappers.input.TokenInputMapper;
import com.template.sb.modules.auth.application.mappers.input.UserInputMapper;
import com.template.sb.modules.auth.application.mappers.output.UserOutputMapper;
import com.template.sb.modules.auth.domain.model.TokenModel;
import com.template.sb.modules.auth.domain.model.UserModel;
import com.template.sb.modules.auth.domain.services.AuthDomainService;
import com.template.sb.modules.auth.domain.services.TokenDomainService;
import com.template.sb.shared.mail.EmailSenderPort;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreateAccountUseCase {

    private final AuthDomainService authDomainService;
    private final TokenDomainService tokenDomainService;
    private final EmailSenderPort emailSenderPort;

    public AuthResponseDto execute(CreateAccountDto dto) {
        UserModel userModel = UserInputMapper.fromCreateToModel(dto);
        UserModel savedUser = this.authDomainService.create(userModel);

        String otpCode = this.tokenDomainService.generateToken(); 

        TokenModel tokenModel = TokenInputMapper.fromCreateToModel(savedUser.getId(), otpCode);
        this.tokenDomainService.create(tokenModel);

        String message = "User created, verify your email to activate your account.";

        Map<String, Object> emailVariables = Map.of(
            "name", savedUser.getFullName(),
            "otpCode", otpCode
        );

        this.emailSenderPort.sendHtmlEmail(
            savedUser.getEmail(), 
            "Bienvenido a PostFlow", 
            "welcome-email", 
            emailVariables
        );

        AuthResponseDto authResponseDto = UserOutputMapper.withMessage(message, savedUser);
        return authResponseDto;
    }

}
