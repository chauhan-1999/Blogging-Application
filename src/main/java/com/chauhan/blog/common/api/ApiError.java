package com.chauhan.blog.common.api;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
@Builder
public class ApiError {

    private String code;

    private String message;

    private final Instant timestamp = Instant.now();

    private final List<String> details;

}
