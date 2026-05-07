package com.school.forage.service;

import org.springframework.stereotype.Service;

import com.school.forage.entity.Statut;
import com.school.forage.repository.StatutRepository;

@Service
public class StatutService {

    private final StatutRepository repository;

    public StatutService(StatutRepository repository) {
        this.repository = repository;
    }

    public Statut getByLabel(String label) {
        return repository.findByLabel(label)
                .orElseThrow(() -> new RuntimeException("Statut introuvable: " + label));
    }

}