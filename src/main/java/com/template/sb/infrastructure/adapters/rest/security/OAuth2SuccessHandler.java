package com.template.sb.infrastructure.adapters.rest.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();

        String email = oAuth2User.getAttribute("email");
        String name  = oAuth2User.getAttribute("name");
        String sub   = oAuth2User.getAttribute("sub"); // Google ID

        // 👉 AQUÍ
        // - crear/buscar usuario en BD
        // - generar JWT
        // - guardar refresh token
        // - etc.
        System.out.println("OAuth2 Success Handler:");
        response.sendRedirect("http://localhost:8080/auth/login-success");
    }
}
