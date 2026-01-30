package com.example.rest.mapper;

import com.example.rest.dto.request.CreateUser;
import com.example.rest.dto.response.UserResponse;
import com.example.rest.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


@Component
public class UserMapper {
    public User toEntity(CreateUser dto) {
        var user = new User();

        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setAge(dto.age());

        return user;
    }

    public UserResponse toDto(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge()
        );
    }

    public List<UserResponse> toDtoList(List<User> users) {
        return users.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
