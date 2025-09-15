
package com.pagam.controller;

import com.pagam.dto.AuthRequest;
import com.pagam.dto.AuthResponse;
import com.pagam.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}