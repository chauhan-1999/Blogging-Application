package com.chauhan.blog.user.dto;


import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class UpdateProfileRequest {

    @Size(max = 500, message = "Bio can be at most 500 characters")
    private String bio;
}