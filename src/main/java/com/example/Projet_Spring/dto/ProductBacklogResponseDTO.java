package com.example.Projet_Spring.dto;

public class ProductBacklogResponseDTO {

    private Long id;
    private String nom;
private String description;
    private int totalUserStories;
    private int totalEpics;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public int getTotalUserStories() {
        return totalUserStories;
    }
    public void setTotalUserStories(int totalUserStories) {
        this.totalUserStories = totalUserStories;
    }
    public int getTotalEpics() {
        return totalEpics;
    }
    public void setTotalEpics(int totalEpics) {
        this.totalEpics = totalEpics;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}

