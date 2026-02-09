package com.example.carwash.controller;

import com.example.carwash.dto.Login;
import com.example.carwash.dto.Register;
import com.example.carwash.entity.User;
import com.example.carwash.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService auth;

    @PostMapping("/register")
    public User register(@RequestBody Register reg) {
        return auth.register(reg);
    }

    @PostMapping("/login")
    public User login(@RequestBody Login reg) {
        return auth.login(reg);
    }
}
