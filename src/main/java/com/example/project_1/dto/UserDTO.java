package com.example.project_1.dto;

import lombok.*;

import java.util.Set;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class UserDTO {
    private Long id;
    private String employeeId;
    private String name;
    private String email;
    private String contactNo;

    private AddressDTO address;          // inline address DTO
    private Set<String> roles;           // role names for simplicity
}
