package com.chauhan.blog.post.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
public class CommentResponse {

    private UUID id;

    private String author;

    private String content;

    private Instant createdAt;
}
