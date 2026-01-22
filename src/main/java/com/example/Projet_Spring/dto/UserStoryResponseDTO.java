package com.example.Projet_Spring.dto;

import com.example.Projet_Spring.model.Priorite;
import com.example.Projet_Spring.model.Statut;

public class UserStoryResponseDTO {

    private Long id;
    private String titre;
    private String description;
    private Priorite priority;
    private Statut statut;

    private Long epicId;
    private String epicName;

    private Long sprintId;

    private String concernedUser; // extrait depuis "tant que ..."

    public Priorite getPriority() {
        return priority;
    }
    public void setPriority(Priorite priority) {
        this.priority = priority;
    }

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

}
