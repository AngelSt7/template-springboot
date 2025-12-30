package com.template.sb.modules.auth.application.dto.output;

public record AuthResponseDto(
    String message,
    AuthInfoDto authInfoDto
) {
}
