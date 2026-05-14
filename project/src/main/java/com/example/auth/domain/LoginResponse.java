package com.example.auth.domain;

public record LoginResponse(
        String userId,
        String username,
        String message
) {
}
