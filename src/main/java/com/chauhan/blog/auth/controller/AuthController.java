package com.chauhan.blog.auth.controller;

import com.chauhan.blog.auth.dto.AuthResponse;
import com.chauhan.blog.auth.dto.LoginRequest;
import com.chauhan.blog.auth.dto.RegisterRequest;
import com.chauhan.blog.auth.security.util.CustomUserPrincipal;
import com.chauhan.blog.auth.service.AuthService;
import com.chauhan.blog.auth.service.CookieService;
import com.chauhan.blog.common.api.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final CookieService cookieService;

    public AuthController(AuthService authService , CookieService cookieService) {
        this.authService = authService;
        this.cookieService = cookieService;
    }


    /**
     * Registers a new user in the system.
     *
     * Flow:
     * 1. Validates registration payload
     * 2. Creates user with USER role
     * 3. Hashes password securely
     * 4. Issues JWT access & refresh tokens
     *
     * @param request registration details
     * @return JWT access and refresh tokens
     */

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(

            @RequestBody @Valid RegisterRequest request ,  HttpServletResponse response) {

        logger.debug("POST /auth/register for email={}", request.getEmail());

        AuthResponse authResponse = authService.register(request , response);
        return ResponseEntity.ok(ApiResponse.success(200, authResponse));
    }



    /**
     * Authenticates a user and issues JWT tokens.
     */


    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(

            @RequestBody @Valid LoginRequest request , HttpServletResponse response) {

        logger.debug("POST /auth/login for email={}", request.getEmail());

        AuthResponse authResponse = authService.login(request , response);
        return ResponseEntity.ok(ApiResponse.success(200, authResponse));
    }



    /**
     * Refreshes JWT access token using a refresh token.
     */

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(
            HttpServletRequest request,
            HttpServletResponse response) {

        logger.debug("POST /auth/refresh");

        AuthResponse authResponse = authService.refresh(request , response);
        return ResponseEntity.ok(ApiResponse.success(200, authResponse));
    }


    /**
     * Logs out the user by revoking the refresh token.
     */

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(

            HttpServletRequest request,
            HttpServletResponse response) {

        logger.debug("POST /auth/logout");

        authService.logout(request , response);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }





    @PostMapping("/logout-all")
    public ResponseEntity<ApiResponse<Void>> logoutAll(
            @AuthenticationPrincipal CustomUserPrincipal principal,
            HttpServletResponse response
    ) {

        logger.debug("POST /auth/logout-all for userId={}", principal.getUserId());
        authService.logoutAll(principal.getUserId());
        cookieService.clearRefreshToken(response);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }
}