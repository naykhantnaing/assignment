package com.bib.assignment2.config;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        boolean admin = authentication.getAuthorities().stream()
                .anyMatch((authority -> "ROLE_ADMIN".equals(authority.getAuthority())));
        String target = admin ? "/admin" : "/manager";
        response.sendRedirect(request.getContextPath() + target);
    }
}
