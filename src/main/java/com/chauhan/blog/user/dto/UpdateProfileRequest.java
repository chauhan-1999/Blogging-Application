package com.chauhan.blog.user.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Schema(description = "Request payload to update current user profile")
@Getter
public class UpdateProfileRequest {

    @Schema(description = "Short bio", example = "backend developer")
    @Size(max = 500, message = "Bio can be at most 500 characters")
    private String bio;
}