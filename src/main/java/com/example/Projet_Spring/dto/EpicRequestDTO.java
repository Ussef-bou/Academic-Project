package com.example.Projet_Spring.dto;

public class EpicRequestDTO {

    private String titre;
    private String description;
    private Long productBacklogId;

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
    public Long getProductBacklogId() {
        return productBacklogId;
    }
    public void setProductBacklogId(Long productBacklogId) {
        this.productBacklogId = productBacklogId;
    }
}

