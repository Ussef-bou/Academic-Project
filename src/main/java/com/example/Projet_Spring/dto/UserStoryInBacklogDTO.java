package com.example.Projet_Spring.dto;

import com.example.Projet_Spring.model.Priorite;

public class UserStoryInBacklogDTO {
    private String titre;
    private String description;
    private Priorite priorite;
    private Long authorId;   // Id du créateur
    private Long epicId;     // facultatif

    // Getters & Setters
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Priorite getPriorite() { return priorite; }
    public void setPriorite(Priorite priorite) { this.priorite = priorite; }

    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }

    public Long getEpicId() { return epicId; }
    public void setEpicId(Long epicId) { this.epicId = epicId; }
}
