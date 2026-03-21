package com.chauhan.blog.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Schema(description = "Request payload for user login")
@Getter
public class LoginRequest {

    @Schema(description = "Registered email address", example = "naruto@example.com")
    @NotBlank
    @Email
    private String email;

    @Schema(description = "Account password", example = "StrongPass@123")
    @NotBlank
    private String password;
}
