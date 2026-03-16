package com.chauhan.blog.admin.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AdminStatsResponse {

    private long totalUsers;

    private long totalPosts;

    private long totalComments;

    private long totalLikes;
}

