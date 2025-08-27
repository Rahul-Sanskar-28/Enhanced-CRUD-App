package com.example.project_1.service;

import com.example.project_1.dto.UserDTO;

import java.util.List;

public interface UserService {
    UserDTO create(UserDTO dto);
    UserDTO update(Long id, UserDTO dto);
    void delete(Long id);
    UserDTO getById(Long id);
    List<UserDTO> getByName(String name);

    // roles and address helpers
    UserDTO addRole(Long userId, String roleName);
    UserDTO removeRole(Long userId, String roleName);
}
