package com.example.project_1.service.impl;

import com.example.project_1.dto.RoleDTO;
import com.example.project_1.model.Role;
import com.example.project_1.repository.RoleRepository;
import com.example.project_1.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleDTO create(RoleDTO dto) {
        log.info("Creating role {}", dto.getName());
        Role r = roleRepository.save(Role.builder().name(dto.getName()).build());
        return new RoleDTO(r.getId(), r.getName());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RoleDTO> getAll() {
        log.debug("Listing all roles");
        return roleRepository.findAll().stream()
                .map(r -> new RoleDTO(r.getId(), r.getName()))
                .toList();
    }

    @Override
    public void delete(Long id) {
        log.warn("Deleting role id={}", id);
        roleRepository.deleteById(id);
    }
}
