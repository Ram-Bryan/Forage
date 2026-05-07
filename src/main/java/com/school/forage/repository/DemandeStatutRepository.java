package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.DemandeStatut;
import com.school.forage.entity.Demande;

import java.util.List;

public interface DemandeStatutRepository extends JpaRepository<DemandeStatut, Long> {

    DemandeStatut findTopByDemandeOrderByDateDesc(Demande demande); 
    List<DemandeStatut> findByDemandeOrderByDateDesc(Demande demande);
}