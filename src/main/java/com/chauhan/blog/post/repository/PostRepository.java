package com.chauhan.blog.post.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.chauhan.blog.post.model.Post;
import com.chauhan.blog.post.model.PostStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
    Optional<Post> findBySlugAndStatus(String slug, PostStatus status);
    Page<Post> findByStatus(PostStatus status, Pageable pageable);
    boolean existsBySlug(String slug);
}
