package com.chauhan.blog.post.dto;

import com.chauhan.blog.post.model.PostStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

@Getter
@Builder
public class PostResponse {

    private UUID id;

    private String title;

    private String slug;

    private String content;

    private PostStatus status;

    private String author;

    private Set<String> tags;

    private long likes;

    private Instant createdAt;
}

