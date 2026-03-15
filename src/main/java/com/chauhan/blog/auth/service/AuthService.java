package com.chauhan.blog.auth.service;

import com.chauhan.blog.auth.dto.AuthResponse;
import com.chauhan.blog.auth.dto.LoginRequest;
import com.chauhan.blog.auth.dto.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.UUID;

public interface AuthService {
    AuthResponse register(RegisterRequest request, HttpServletResponse response);

    AuthResponse login(LoginRequest request, HttpServletResponse response);

    AuthResponse refresh(HttpServletRequest request, HttpServletResponse response);

    void logout(HttpServletRequest request, HttpServletResponse response);

    void logoutAll(UUID userId);

}
