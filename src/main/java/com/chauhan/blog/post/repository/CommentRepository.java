package com.chauhan.blog.post.repository;

import com.chauhan.blog.post.model.Comment;
import com.chauhan.blog.post.model.CommentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CommentRepository extends JpaRepository<Comment, UUID> {
    List<Comment> findByPostIdAndStatus(UUID postId, CommentStatus status);
}
