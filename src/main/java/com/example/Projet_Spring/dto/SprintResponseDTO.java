package com.example.Projet_Spring.dto;

import com.example.Projet_Spring.model.SprintStatus;
import java.time.LocalDate;

public class SprintResponseDTO {
    private Long id;
    private String nom;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private SprintStatus statut;
    private Long productBacklogId;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public SprintStatus getStatut() { return statut; }
    public void setStatut(SprintStatus statut) { this.statut = statut; }

    public Long getProductBacklogId() { return productBacklogId; }
    public void setProductBacklogId(Long productBacklogId) { this.productBacklogId = productBacklogId; }
}
