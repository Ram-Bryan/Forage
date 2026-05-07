package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.Statut;

import java.util.Optional;


public interface StatutRepository extends JpaRepository<Statut, Long> {
    Optional<Statut> findByLabel(String label);

}