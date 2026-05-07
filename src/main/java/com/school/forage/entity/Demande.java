package com.school.forage.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import java.time.LocalDateTime;
import java.util.List;

@Entity
public class Demande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reference;

    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "id_commune", nullable = false)
    private Commune commune;

    private String lieu;

    @Column(name = "date_demande")
    private LocalDateTime dateDemande;

    @OneToMany(mappedBy = "demande")
    private List<DemandeStatut> historique;

    @Transient
    private Statut currentStatut;

    public Demande(){}

    public Demande(String reference, Client client, Commune commune, String lieu, LocalDateTime dateDemande,
            List<DemandeStatut> historique, Statut currentStatut) {
        this.reference = reference;
        this.client = client;
        this.commune = commune;
        this.lieu = lieu;
        this.dateDemande = dateDemande;
        this.historique = historique;
        this.currentStatut = currentStatut;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Commune getCommune() {
        return commune;
    }

    public void setCommune(Commune commune) {
        this.commune = commune;
    }

    public String getLieu() {
        return lieu;
    }

    public void setLieu(String lieu) {
        this.lieu = lieu;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public List<DemandeStatut> getHistorique() {
        return historique;
    }

    public void setHistorique(List<DemandeStatut> historique) {
        this.historique = historique;
    }

    public Statut getCurrentStatut() {
        return currentStatut;
    }

    public void setCurrentStatut(Statut currentStatut) {
        this.currentStatut = currentStatut;
    }
}
