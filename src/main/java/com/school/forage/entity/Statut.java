package com.school.forage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Id;
import java.util.List;

@Entity
public class Statut {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String label;

    @OneToMany(mappedBy = "statut")
    private List<DemandeStatut> historiques;

    public Statut(String label, List<DemandeStatut> historiques) {
        this.label = label;
        this.historiques = historiques;
    }

    public Statut(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<DemandeStatut> getHistoriques() {
        return historiques;
    }

    public void setHistoriques(List<DemandeStatut> historiques) {
        this.historiques = historiques;
    }
}
