package com.example.Projet_Spring.dto;

public class ProductBacklogRequestDTO {

    private String nom;
private String description;
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getNom() {
        return nom;
    }
    public void setDescription(String description) {
        this.description = description;

    }
    public String getDescription() {
        return description;
    }
}

