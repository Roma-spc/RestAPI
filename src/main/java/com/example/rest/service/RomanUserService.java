package com.example.rest.service;

import com.example.rest.dto.StudentName;
import com.example.rest.dto.request.CreateUser;
import com.example.rest.dto.request.UpdateUser;
import com.example.rest.dto.response.UserResponse;
import com.example.rest.mapper.UserMapper;
import com.example.rest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RomanUserService implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Override
    public StudentName getStudentName() {
        return StudentName.ROMAN;
    }

    @Override
    public List<UserResponse> getAll() {
        var users = repository.findAll();
        return mapper.toDtoList(users);
    }

    @Override
    public UserResponse getById(UUID id) {
        var user = repository.findById(id)
                .orElseThrow( () -> new RuntimeException("User not found: " + id));
        return mapper.toDto(user);
    }

    @Override
    public UserResponse create(CreateUser dto) {
        var user = mapper.toEntity(dto);
        return mapper.toDto(repository.save(user));
    }

    @Override
    public void deleteById(UUID id) {
        var user = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + id)
                );

        repository.delete(user);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }

    @Override
    public UserResponse update(UUID id, UpdateUser dto) {
        var user = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found: " + id)
                );
        if (dto.name() != null)
            user.setName(dto.name());

        if (dto.email() != null)
            user.setEmail(dto.email());

        if (dto.age() != null)
            user.setAge(dto.age());

        return mapper.toDto(repository.save(user));
    }
}
