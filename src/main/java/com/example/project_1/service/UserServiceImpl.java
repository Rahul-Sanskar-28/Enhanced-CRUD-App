package com.example.project_1.service.impl;

import com.example.project_1.dto.AddressDTO;
import com.example.project_1.dto.UserDTO;
import com.example.project_1.model.Address;
import com.example.project_1.model.Role;
import com.example.project_1.model.User;
import com.example.project_1.repository.RoleRepository;
import com.example.project_1.repository.UserRepository;
import com.example.project_1.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    /* ===== Mapping helpers ===== */
    private UserDTO toDto(User u) {
        Address a = u.getAddress();
        AddressDTO ad = a == null ? null :
                AddressDTO.builder()
                        .id(a.getId()).line1(a.getLine1()).line2(a.getLine2())
                        .city(a.getCity()).state(a.getState())
                        .postalCode(a.getPostalCode()).country(a.getCountry())
                        .build();

        Set<String> roles = u.getRoles().stream().map(Role::getName).collect(Collectors.toSet());

        return UserDTO.builder()
                .id(u.getId())
                .employeeId(u.getEmployeeId())
                .name(u.getName())
                .email(u.getEmail())
                .contactNo(u.getContactNo())
                .address(ad)
                .roles(roles)
                .build();
    }

    private void apply(User u, UserDTO dto) {
        u.setEmployeeId(dto.getEmployeeId());
        u.setName(dto.getName());
        u.setEmail(dto.getEmail());
        u.setContactNo(dto.getContactNo());
        if (dto.getAddress() != null) {
            AddressDTO ad = dto.getAddress();
            Address a = u.getAddress() == null ? new Address() : u.getAddress();
            a.setLine1(ad.getLine1());
            a.setLine2(ad.getLine2());
            a.setCity(ad.getCity());
            a.setState(ad.getState());
            a.setPostalCode(ad.getPostalCode());
            a.setCountry(ad.getCountry());
            u.setAddress(a);
        }
        if (dto.getRoles() != null) {
            Set<Role> rs = dto.getRoles().stream()
                    .map(name -> roleRepository.findByName(name)
                            .orElseThrow(() -> new EntityNotFoundException("Role not found: " + name)))
                    .collect(Collectors.toSet());
            u.setRoles(rs);
        }
    }

    @Override
    public UserDTO create(UserDTO dto) {
        log.info("Creating user: empId={}, email={}", dto.getEmployeeId(), dto.getEmail());
        User u = new User();
        apply(u, dto);
        return toDto(userRepository.save(u));
    }

    @Override
    public UserDTO update(Long id, UserDTO dto) {
        log.info("Updating user id={}", id);
        User u = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + id));
        apply(u, dto);
        return toDto(userRepository.save(u));
    }

    @Override
    public void delete(Long id) {
        log.warn("Deleting user id={}", id);
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getById(Long id) {
        log.debug("Fetching user by id={}", id);
        return userRepository.findById(id).map(this::toDto)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> getByName(String name) {
        log.debug("Fetching users by name={}", name);
        return userRepository.findByNameIgnoreCase(name)
                .stream().map(this::toDto).toList();
    }

    @Override
    public UserDTO addRole(Long userId, String roleName) {
        log.info("Adding role {} to user {}", roleName, userId);
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + userId));
        Role r = roleRepository.findByName(roleName)
                .orElseThrow(() -> new EntityNotFoundException("Role not found: " + roleName));
        u.getRoles().add(r);
        return toDto(u);
    }

    @Override
    public UserDTO removeRole(Long userId, String roleName) {
        log.info("Removing role {} from user {}", roleName, userId);
        User u = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + userId));
        u.getRoles().removeIf(r -> r.getName().equals(roleName));
        return toDto(u);
    }
}
