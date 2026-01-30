package com.example.rest.service;

import com.example.rest.dto.StudentName;
import com.example.rest.dto.request.CreateUser;
import com.example.rest.dto.request.UpdateUser;
import com.example.rest.dto.response.UserResponse;
import com.example.rest.entity.User;

import java.util.List;
import java.util.UUID;

public interface UserService {
    StudentName getStudentName();
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    UserResponse create(CreateUser dto);
    void deleteById(UUID id);
    void deleteAll();
    UserResponse update(UUID id, UpdateUser dto);
}
