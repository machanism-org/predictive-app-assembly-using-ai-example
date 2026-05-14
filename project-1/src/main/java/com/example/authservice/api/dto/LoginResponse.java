package com.example.authservice.api.dto;

import java.util.UUID;

public class LoginResponse {

    private UUID id;
    private String key;

    public LoginResponse(UUID id, String key) {
        this.id = id;
        this.key = key;
    }

    public UUID getId() {
        return id;
    }

    public String getKey() {
        return key;
    }
}
