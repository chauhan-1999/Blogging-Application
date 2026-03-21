package com.chauhan.blog.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Comment response")
@Getter
@Builder
public class CommentResponse {

    @Schema(
            description = "Unique identifier of the comment",
            example = "c1234567-89ab-4def-9012-abcdef123456"
    )
    private UUID id;

    @Schema(
            description = "Username of the commenter",
            example = "Tarun"
    )
    private String author;

    @Schema(
            description = "Comment text",
            example = "This post explained REST API design really well!"
    )
    private String content;

    @Schema(
            description = "Comment creation timestamp",
            example = "2026-01-01T11:05:00Z"
    )
    private Instant createdAt;
}
