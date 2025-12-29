package com.template.sb.modules.auth.infrastructure.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import com.template.sb.infrastructure.security.PublicEndpoints;
import com.template.sb.modules.auth.infrastructure.web.services.CookieService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    // private final InfoUserUseCase infoUserUseCase;
    private final CookieService cookieService;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return PublicEndpoints.isPublic(path);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String cookie = this.cookieService.getValue(request);
        if (cookie == null || cookie.isEmpty()) {
            filterChain.doFilter(request, response);
            return;
        }

        String userId = this.jwtService.decode(cookie);

        if (userId != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // AuthResponseDto info = this.infoUserUseCase.execute(userId);
            
            // if (info.data() == null) {
            //     filterChain.doFilter(request, response);
            //     return;
            // }

            // UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(info, null,
            //         Collections.emptyList());
            // authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            // SecurityContextHolder.getContext().setAuthentication(authToken);
        }
        filterChain.doFilter(request, response);
    }

}
