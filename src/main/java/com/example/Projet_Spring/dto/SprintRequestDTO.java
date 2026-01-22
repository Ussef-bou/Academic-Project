package com.example.Projet_Spring.dto;

import java.time.LocalDate;

public class SprintRequestDTO {
    private String nom;
    private String description;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Long productBacklogId; // pour lier le sprint à un Product Backlog

    // Getters & Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public Long getProductBacklogId() { return productBacklogId; }
    public void setProductBacklogId(Long productBacklogId) { this.productBacklogId = productBacklogId; }
}
