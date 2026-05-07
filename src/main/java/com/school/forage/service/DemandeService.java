package com.school.forage.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import com.school.forage.entity.*;
import com.school.forage.repository.DemandeRepository;

@Service
public class DemandeService {

    private final DemandeRepository demandeRepository;
    private final StatutService statutService;
    private final DemandeStatutService demandeStatutService;

    public DemandeService(DemandeRepository demandeRepository, StatutService statutService,
            DemandeStatutService demandeStatutService) {
        this.demandeRepository = demandeRepository;
        this.statutService = statutService;
        this.demandeStatutService = demandeStatutService;
    }

    @Transactional
    public Demande create(Demande demande) {
        Demande saved = demandeRepository.save(demande);
        String ref = genererReference(saved.getClient(), saved.getId());
        saved.setReference(ref);
        saved = demandeRepository.save(saved);

        Statut statutInitial = statutService.getByLabel("demande_creer");
        demandeStatutService.addStatut(saved, statutInitial);

        return saved;
    }

    public List<Demande> getAll() {
        List<Demande> demandes = demandeRepository.findAll();

        for (Demande d : demandes) {
            enrichWithCurrentStatut(d);
        }

        return demandes;
    }

    public Demande getById(Long id) {
        Demande d = demandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        enrichWithCurrentStatut(d);

        return d;
    }

    @Transactional
    public Demande update(Demande demande) {
        return demandeRepository.save(demande);
    }

    @Transactional
    public void deleteById(Long id) {
        demandeRepository.deleteById(id);
    }

    @Transactional
    public void changerStatut(Long demandeId, String labelStatut) {

        Demande demande = getById(demandeId);
        Statut statut = statutService.getByLabel(labelStatut);
        demandeStatutService.addStatut(demande, statut);
        
    }

    public String genererReference(Client client, Long id) {
        String nomClient = (client != null && client.getNom() != null) ? client.getNom() : "CLIENT";
        return nomClient.toUpperCase() + "-" + id;
    }

    public void enrichWithCurrentStatut(Demande d) {
        Statut current = demandeStatutService.getCurrentStatut(d);
        d.setCurrentStatut(current);
    }

}
