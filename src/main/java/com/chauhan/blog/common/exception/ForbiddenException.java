package com.chauhan.blog.common.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends ApiException {
    public ForbiddenException(ErrorCode code, String message) {
        super(code, message, HttpStatus.FORBIDDEN);
    }
}
