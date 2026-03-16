package com.chauhan.blog.admin.service;

import com.chauhan.blog.admin.dto.AdminStatsResponse;
import com.chauhan.blog.admin.dto.UserAdminResponse;
import com.chauhan.blog.post.model.PostStatus;
import com.chauhan.blog.user.model.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AdminService {

    Page<UserAdminResponse> listUsers(Pageable pageable);

    void blockUser(UUID userId);

    void unblockUser(UUID userId);

    void changePostStatus(UUID postId, PostStatus status);

    void deletePost(UUID postId);

    void deleteComment(UUID commentId);

    AdminStatsResponse stats();

    void updateUserRole(UUID userId, Role role);
}