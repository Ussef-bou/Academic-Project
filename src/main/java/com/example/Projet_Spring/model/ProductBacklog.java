package com.example.Projet_Spring.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class ProductBacklog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String description;

    @OneToMany(
            mappedBy = "productBacklog",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Epic> epics;

    @OneToMany(
            mappedBy = "productBacklog",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<UserStory> userStories;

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

    public List<Epic> getEpics() {
        return epics;
    }
    public void setEpics(List<Epic> epics) {
        this.epics = epics;
    }

    public List<UserStory> getUserStories() {
        return userStories;
    }

    public void setUserStories(List<UserStory> userStories) {
        this.userStories = userStories;
    }
}
