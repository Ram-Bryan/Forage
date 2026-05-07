package com.school.forage.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.school.forage.entity.*;
import com.school.forage.repository.DemandeStatutRepository;

@Service
public class DemandeStatutService {
    
    private final DemandeStatutRepository demandeStatutRepository;

    public DemandeStatutService(DemandeStatutRepository demandeStatutRepository) {
        this.demandeStatutRepository = demandeStatutRepository;
    }
    
    public DemandeStatut addStatut(Demande demande, Statut statut) {

        DemandeStatut ds = new DemandeStatut();
        ds.setDemande(demande);
        ds.setStatut(statut);
        ds.setDate(LocalDateTime.now());

        return demandeStatutRepository.save(ds);
    }   

    public Statut getCurrentStatut(Demande demande) {
        DemandeStatut ds = demandeStatutRepository
                .findTopByDemandeOrderByDateDesc(demande);

        return (ds != null) ? ds.getStatut() : null;
    }

    public List<DemandeStatut> getHistorique(Demande demande) {
        return demandeStatutRepository.findByDemandeOrderByDateDesc(demande);
    }
}