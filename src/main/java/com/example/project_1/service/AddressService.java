package com.example.project_1.service;

import com.example.project_1.dto.AddressDTO;

public interface AddressService {
    AddressDTO create(AddressDTO dto);
    AddressDTO update(Long id, AddressDTO dto);
    void delete(Long id);
    AddressDTO getById(Long id);
}
