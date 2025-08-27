package com.example.project_1.service;

import com.example.project_1.dto.RoleDTO;

import java.util.List;

public interface RoleService {
    RoleDTO create(RoleDTO dto);
    List<RoleDTO> getAll();
    void delete(Long id);
}
