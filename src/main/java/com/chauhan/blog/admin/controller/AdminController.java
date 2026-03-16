package com.chauhan.blog.admin.controller;

import com.chauhan.blog.admin.dto.AdminStatsResponse;
import com.chauhan.blog.admin.dto.UpdateUserRoleRequest;
import com.chauhan.blog.admin.dto.UserAdminResponse;
import com.chauhan.blog.admin.service.AdminService;
import com.chauhan.blog.common.api.ApiResponse;
import com.chauhan.blog.common.api.PageMeta;
import com.chauhan.blog.post.model.PostStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    private static final Logger log = LoggerFactory.getLogger(AdminController.class);

    private final AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<?>> listUsers(
            @PageableDefault(size = 20) Pageable pageable) {

        Page<UserAdminResponse> page = adminService.listUsers(pageable);

        PageMeta meta = PageMeta.builder()
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();

        return ResponseEntity.ok(ApiResponse.success(200, page.getContent(), meta));
    }

    @PostMapping("/users/{id}/block")
    public ResponseEntity<ApiResponse<Void>> blockUser(@PathVariable UUID id) {
        adminService.blockUser(id);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }

    @PostMapping("/users/{id}/unblock")
    public ResponseEntity<ApiResponse<Void>> unblockUser(@PathVariable UUID id) {
        adminService.unblockUser(id);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }

    @PostMapping("/posts/{id}/status")
    public ResponseEntity<ApiResponse<Void>> changePostStatus(
            @PathVariable UUID id,
            @RequestParam @NotNull PostStatus status) {

        adminService.changePostStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }

    @DeleteMapping("/posts/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable UUID id) {
        adminService.deletePost(id);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }

    @DeleteMapping("/comments/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteComment(@PathVariable UUID id) {
        adminService.deleteComment(id);
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<AdminStatsResponse>> stats() {
        return ResponseEntity.ok(ApiResponse.success(200, adminService.stats()));
    }

    @PatchMapping("/users/{id}/role")
    public ResponseEntity<ApiResponse<Void>> updateUserRole(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateUserRoleRequest request) {

        adminService.updateUserRole(id, request.getRole());
        return ResponseEntity.ok(ApiResponse.success(200, null));
    }
}
