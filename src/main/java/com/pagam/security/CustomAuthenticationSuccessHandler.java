package com.pagam.security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        String redirectUrl = "/dashboard";
        for (GrantedAuthority auth : authentication.getAuthorities()) {
            String role = auth.getAuthority();
            if (role.equals("ROLE_ADMIN")) {
                redirectUrl = "/dashboard/admin-home";
                break;
            } else if (role.equals("ROLE_ACHETEUR")) {
                redirectUrl = "/dashboard/acheteur-home";
                break;
            } else if (role.equals("ROLE_AGRICULTEUR")) {
                redirectUrl = "/dashboard/agriculteur-home";
                break;
            } else if (role.equals("ROLE_DECIDEUR")) {
                redirectUrl = "/dashboard/decideur-home";
                break;
            }
        }
        response.sendRedirect(redirectUrl);
    }
}
