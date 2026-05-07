package com.school.forage.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.school.forage.entity.Region;
import com.school.forage.repository.RegionRepository;

@Service
public class RegionService {

    private final RegionRepository repository;

    public RegionService(RegionRepository repository) {
        this.repository = repository;
    }

    public Region save(Region region) {
        return repository.save(region);
    }

    public List<Region> getAll() {
        return repository.findAll();
    }

    public Region getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Region introuvable"));
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
