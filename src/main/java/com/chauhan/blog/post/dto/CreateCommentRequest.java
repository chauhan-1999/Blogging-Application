package com.chauhan.blog.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;


@Schema(description = "Request payload to add a comment to a post")
@Getter
public class CreateCommentRequest {
    @Schema(
            description = "Comment content",
            example = "This post explained REST API design really well!"
    )
    @NotBlank
    private String content;
}


