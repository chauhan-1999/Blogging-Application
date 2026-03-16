package com.chauhan.blog.admin.dto;

import com.chauhan.blog.user.model.Role;
import jakarta.validation.constraints.NotNull;

public class UpdateUserRoleRequest {
    @NotNull
    private Role role;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
