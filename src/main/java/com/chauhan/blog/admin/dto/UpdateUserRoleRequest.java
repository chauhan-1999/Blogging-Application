package com.chauhan.blog.admin.dto;

import com.chauhan.blog.user.model.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Request body for updating a user's administrative role")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserRoleRequest {

    @Schema(
            description = "The new role to assign to the user",
            example = "ADMIN",
            allowableValues = {"USER", "MODERATOR", "ADMIN"} // Update based on your actual Role Enum
    )
    @NotNull(message = "Role must not be null")
    private Role role;

}