package com.example.Projet_Spring.dto;

import java.util.List;

public class ProductBacklogDetailsDTO {

    private Long id;
    private String nom;
    private String description;

    private List<EpicResponseDTO> epics;
    private List<UserStoryResponseDTO> userStories;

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
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public List<EpicResponseDTO> getEpics() {
        return epics;
    }
    public void setEpics(List<EpicResponseDTO> epics) {
        this.epics = epics;
    }
    public List<UserStoryResponseDTO> getUserStories() {
        return userStories;
    }
    public void setUserStories(List<UserStoryResponseDTO> userStories) {
        this.userStories = userStories;
    }

}
