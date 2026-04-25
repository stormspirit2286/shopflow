package com.shopflow.shopflowbackend.dto.response;

import java.util.UUID;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UserInfo user
) {
    public record UserInfo(
            UUID id,
            String name,
            String username,
            String email,
            String role
    ) {}
}
