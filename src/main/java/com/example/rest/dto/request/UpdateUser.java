package com.example.rest.dto.request;

public record UpdateUser (
        String name,
        String email,
        Integer age
) {}
