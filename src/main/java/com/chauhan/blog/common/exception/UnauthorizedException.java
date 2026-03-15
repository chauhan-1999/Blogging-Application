package com.chauhan.blog.common.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends ApiException {

    public UnauthorizedException(ErrorCode code, String message) {
        super(code, message, HttpStatus.UNAUTHORIZED);
    }
}