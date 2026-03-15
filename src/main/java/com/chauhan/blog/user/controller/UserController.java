package com.chauhan.blog.user.controller;

import com.chauhan.blog.common.api.ApiResponse;
import com.chauhan.blog.user.dto.UpdateProfileRequest;
import com.chauhan.blog.user.dto.UserResponse;
import com.chauhan.blog.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getMe() {
        logger.debug("GET /api/v1/users/me");

        UserResponse user = userService.getCurrentUser();
        return ResponseEntity.ok(ApiResponse.success(200, user));
    }

    @PatchMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> updateMe(
            @RequestBody @Valid UpdateProfileRequest request) {

        logger.debug("PUT /api/v1/users/me - update profile");

        UserResponse updated = userService.updateCurrentUser(request);
        return ResponseEntity.ok(ApiResponse.success(200, updated));
    }
}
