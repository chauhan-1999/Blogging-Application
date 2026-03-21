package com.chauhan.blog.user.dto;

import com.chauhan.blog.user.model.Role;
import com.chauhan.blog.user.model.UserStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import java.time.Instant;
import java.util.UUID;


@Schema(description = "User profile response")
@Getter
@Builder
public class UserResponse {
    @Schema(description = "User unique identifier",
            example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
    private UUID id;

    @Schema(description = "Username", example = "naruto")
    private String username;

    @Schema(description = "Email address", example = "naruto@example.com")
    private String email;

    @Schema(description = "Short bio", example = "backend developer")
    private String bio;

    @Schema(description = "User role", example = "USER")
    private Role role;

    @Schema(description = "Account status", example = "ACTIVE")
    private UserStatus status;

    @Schema(description = "Account creation time",
            example = "2026-01-01T10:15:30Z")
    private Instant createdAt;
}
