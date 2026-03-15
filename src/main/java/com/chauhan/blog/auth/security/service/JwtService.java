package com.chauhan.blog.auth.security.service;

import com.chauhan.blog.user.model.User;

public interface JwtService {

    String generateAccessToken(User user);

    String generateRefreshToken();

    String extractUsername(String token);

    boolean isTokenValid(String token, User user);
}
