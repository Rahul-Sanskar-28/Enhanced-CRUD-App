package com.example.project_1.service.impl;

import com.example.project_1.dto.AddressDTO;
import com.example.project_1.model.Address;
import com.example.project_1.repository.AddressRepository;
import com.example.project_1.service.AddressService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    private AddressDTO toDto(Address a) {
        return AddressDTO.builder()
                .id(a.getId()).line1(a.getLine1()).line2(a.getLine2())
                .city(a.getCity()).state(a.getState())
                .postalCode(a.getPostalCode()).country(a.getCountry())
                .build();
    }

    private void apply(Address a, AddressDTO dto) {
        a.setLine1(dto.getLine1());
        a.setLine2(dto.getLine2());
        a.setCity(dto.getCity());
        a.setState(dto.getState());
        a.setPostalCode(dto.getPostalCode());
        a.setCountry(dto.getCountry());
    }

    @Override
    public AddressDTO create(AddressDTO dto) {
        log.info("Creating address for city={}, country={}", dto.getCity(), dto.getCountry());
        Address a = new Address();
        apply(a, dto);
        return toDto(addressRepository.save(a));
    }

    @Override
    public AddressDTO update(Long id, AddressDTO dto) {
        log.info("Updating address id={}", id);
        Address a = addressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found: " + id));
        apply(a, dto);
        return toDto(addressRepository.save(a));
    }

    @Override
    public void delete(Long id) {
        log.warn("Deleting address id={}", id);
        addressRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public AddressDTO getById(Long id) {
        log.debug("Fetching address id={}", id);
        Address a = addressRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Address not found: " + id));
        return toDto(a);
    }
}
