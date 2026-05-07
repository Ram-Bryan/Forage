package com.school.forage.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.school.forage.entity.Commune;
import com.school.forage.repository.CommuneRepository;

@Service
public class CommuneService {

    private final CommuneRepository repository;

    public CommuneService(CommuneRepository repository) {
        this.repository = repository;
    }

    public Commune save(Commune commune) {
        return repository.save(commune);
    }

    public List<Commune> getAll() {
        return repository.findAll();
    }

    public Commune getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commune introuvable"));
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
