package com.school.forage.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.school.forage.entity.District;
import com.school.forage.repository.DistrictRepository;

@Service
public class DistrictService {

    private final DistrictRepository repository;

    public DistrictService(DistrictRepository repository) {
        this.repository = repository;
    }

    public District save(District district) {
        return repository.save(district);
    }

    public List<District> getAll() {
        return repository.findAll();
    }

    public District getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("District introuvable"));
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
