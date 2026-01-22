package com.example.Projet_Spring.dto;

import com.example.Projet_Spring.model.Statut;

public class TaskResponseDTO {

    private Long id;
    private String titre;
    private String description;

    private Statut statut;

    private Long userStoryId;

    private Long assigneeId;
    private String assigneeUsername;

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
    public Statut getStatut() {
        return statut;
    }
    public void setStatut(Statut statut) {
        this.statut = statut;
    }
    public Long getUserStoryId() {
        return userStoryId;
    }
    public void setUserStoryId(Long userStoryId) {
        this.userStoryId = userStoryId;
    }
    public Long getAssigneeId() {
        return assigneeId;
    }
    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }
    public String getAssigneeUsername() {
        return assigneeUsername;
    }
    public void setAssigneeUsername(String assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
    }

}

