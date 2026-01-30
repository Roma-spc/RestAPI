package com.example.rest.controller;

import com.example.rest.dto.StudentName;
import com.example.rest.dto.request.CreateUser;
import com.example.rest.dto.request.UpdateUser;
import com.example.rest.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/user/{student}")
@RequiredArgsConstructor
public class UserController {

    private final Map<StudentName, UserService> resolver;

    @GetMapping
    public ResponseEntity<?> get(@PathVariable StudentName student) {
        var service = resolver.get(student);

        if (service == null) {
            return ResponseEntity.badRequest()
                    .body("Unsupported student: " + student);
        }

        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable StudentName student,
            @PathVariable UUID id
            )
    {
        var service = resolver.get(student);

        if (service == null) return ResponseEntity.badRequest().body("Unsupported student: " + student);

        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping
    public ResponseEntity<?> post(
            @PathVariable StudentName student,
            @RequestBody CreateUser dto
    )
    {
        var service = resolver.get(student);

        if (service == null) {
            return ResponseEntity.badRequest()
                    .body("Unsupported student: " + student);
        }

        var created = service.create(dto);

        return ResponseEntity.ok("User added:\n" + created.toString());
    }


    @DeleteMapping
    public ResponseEntity<?> delete(@PathVariable StudentName student) {
        var service = resolver.get(student);

        if (service == null) {
            return ResponseEntity.badRequest()
                    .body("Unsupported student: " + student);
        }

        service.deleteAll();

        return ResponseEntity.ok("Whole table deleted");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(
            @PathVariable StudentName student,
            @PathVariable UUID id
    )
    {
        var service = resolver.get(student);

        if (service == null) {
            return ResponseEntity.badRequest()
                    .body("Unsupported student: " + student);
        }

        try {
            service.deleteById(id);
            return ResponseEntity.ok("Deleted by id: " + id.toString());

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PatchMapping("/{id}")
    public ResponseEntity<?> patch(
            @PathVariable StudentName student,
            @PathVariable UUID id,
            @RequestBody UpdateUser toUpdateDto
            )
    {
        var service = resolver.get(student);

        var updated = service.update(id, toUpdateDto);

        return ResponseEntity.ok("User updated:\n" + updated.toString());
    }

}
