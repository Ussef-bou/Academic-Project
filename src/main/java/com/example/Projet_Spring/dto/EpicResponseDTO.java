package com.example.Projet_Spring.dto;

import java.util.List;

public class EpicResponseDTO {

    private Long id;
    private String titre;
    private String description;
    private boolean isDefault;

    private List<UserStoryResponseDTO> userStories;
    private int userStoriesCount;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public boolean isDefault() {
        return isDefault;
    }
    public void setDefault(boolean isDefault) {
        this.isDefault = isDefault;
    }
    public List<UserStoryResponseDTO> getUserStories() {
        return userStories;
    }
    public void setUserStories(List<UserStoryResponseDTO> userStories) {
        this.userStories = userStories;
    }
}
