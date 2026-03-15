package com.chauhan.blog.user.service;

import com.chauhan.blog.user.dto.UpdateProfileRequest;
import com.chauhan.blog.user.dto.UserResponse;

public interface UserService {
    UserResponse getCurrentUser();

    UserResponse updateCurrentUser(UpdateProfileRequest request);
}