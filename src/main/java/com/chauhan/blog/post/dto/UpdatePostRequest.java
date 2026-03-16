package com.chauhan.blog.post.dto;

import com.chauhan.blog.post.model.PostStatus;
import jakarta.validation.constraints.Size;
import lombok.Getter;

import java.util.Set;

@Getter
public class UpdatePostRequest {

    @Size(max=200) private String title;

    private String content;

    private Set<@Size(max=50) String> tags;

    private PostStatus status;
}