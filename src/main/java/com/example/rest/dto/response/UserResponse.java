package com.example.rest.dto.response;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String email,
        Integer age
) {}
