package com.template.sb.modules.auth.domain.ports.service;

import java.util.UUID;

public interface JwtPort {
    String get(UUID id);
    String decode(String token);
    Boolean isValid(String token);
}
