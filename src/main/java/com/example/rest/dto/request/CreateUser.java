package com.example.rest.dto.request;

public record CreateUser (
        String name,
        String email,
        Integer age
) {}
