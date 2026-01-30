package com.example.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rest.entity.User;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    @Override
    void deleteAll();
}
