package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.Demande;

public interface DemandeRepository extends JpaRepository<Demande, Long> {

}