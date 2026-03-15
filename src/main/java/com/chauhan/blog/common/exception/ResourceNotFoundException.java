package com.chauhan.blog.common.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ApiException {

    public ResourceNotFoundException(ErrorCode code, String message) {
        super(code, message, HttpStatus.NOT_FOUND);
    }
}
