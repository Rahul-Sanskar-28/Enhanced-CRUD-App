package com.example.project_1.controller;

import com.example.project_1.dto.UserDTO;
import com.example.project_1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDTO> create(@Valid @RequestBody UserDTO dto) {
        log.info("API: Create user {}", dto.getEmail());
        return ResponseEntity.ok(userService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable Long id, @Valid @RequestBody UserDTO dto) {
        log.info("API: Update user {}", id);
        return ResponseEntity.ok(userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("API: Delete user {}", id);
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable Long id) {
        log.info("API: Get user by id {}", id);
        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping("/by-name/{name}")
    public ResponseEntity<List<UserDTO>> getByName(@PathVariable String name) {
        log.info("API: Get users by name {}", name);
        return ResponseEntity.ok(userService.getByName(name));
    }

    // Role operations
    @PostMapping("/{id}/roles/{roleName}")
    public ResponseEntity<UserDTO> addRole(@PathVariable Long id, @PathVariable String roleName) {
        return ResponseEntity.ok(userService.addRole(id, roleName));
    }

    @DeleteMapping("/{id}/roles/{roleName}")
    public ResponseEntity<UserDTO> removeRole(@PathVariable Long id, @PathVariable String roleName) {
        return ResponseEntity.ok(userService.removeRole(id, roleName));
    }
}
