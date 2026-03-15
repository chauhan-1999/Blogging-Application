package com.chauhan.blog.user.dto;

import com.chauhan.blog.user.model.Role;
import com.chauhan.blog.user.model.UserStatus;
import lombok.Builder;
import lombok.Getter;
import java.time.Instant;
import java.util.UUID;


@Getter
@Builder
public class UserResponse {

    private UUID id;
    private String username;
    private String email;
    private String bio;
    private Role role;
    private UserStatus status;
    private Instant createdAt;
}