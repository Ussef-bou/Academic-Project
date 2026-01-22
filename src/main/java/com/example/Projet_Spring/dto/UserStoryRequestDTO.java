package com.example.Projet_Spring.dto;

import com.example.Projet_Spring.model.Priorite;

public class UserStoryRequestDTO {

    private String titre;
    private String description;
    private Priorite priority;
    private Long epicId;          // nullable
    private Long productBacklogId;
    private Long authorId;

    public Priorite getPriority() {
        return priority;
    }
    public void setPriority(Priorite priority) {
        this.priority = priority;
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
    public Long getEpicId() {
        return epicId;
    }
    public void setEpicId(Long epicId) {
        this.epicId = epicId;
    }
    public Long getProductBacklogId() {
        return productBacklogId;
    }
    public void setProductBacklogId(Long productBacklogId) {
        this.productBacklogId = productBacklogId;
    }
    public Long getAuthorId() {
        return authorId;
    }
    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

}

