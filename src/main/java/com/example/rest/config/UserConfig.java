package com.example.rest.config;

import com.example.rest.dto.StudentName;
import com.example.rest.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
public class UserConfig {
    @Bean
    public Map<StudentName, UserService> strategies(final List<UserService> services) {
        return services.stream().collect(
            Collectors.toMap(UserService::getStudentName, Function.identity())
        );
    }
}
