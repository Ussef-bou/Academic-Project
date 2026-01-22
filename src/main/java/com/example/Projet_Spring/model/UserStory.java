package com.example.Projet_Spring.model;



import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_stories")
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    private Priorite priorite;
    private String concernedActor;

    @Enumerated(EnumType.STRING)
    private Statut statut; // TO_DO, IN_PROGRESS, DONE

    @ManyToOne
    @JoinColumn(name = "epic_id", nullable = false)
    private Epic epic; // toujours lié à un epic par défaut si nécessaire

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @ManyToOne
    @JoinColumn(name = "sprint_id")
    private Sprint sprint; // US peut ou non être dans un sprint

    @OneToMany(mappedBy = "userStory", cascade = CascadeType.ALL)
    private List<Task> tasks = new ArrayList<>();
    @ManyToOne
    @JoinColumn(name = "product_backlog_id")
    private ProductBacklog productBacklog;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ProductBacklog getProductBacklog() {
        return productBacklog;
    }

    public void setProductBacklog(ProductBacklog productBacklog) {
        this.productBacklog = productBacklog;
    }
    public Priorite getPriority() {
        return priorite;
    }
    public void setPriority(Priorite priorite) {
        this.priorite = priorite;
    }

    public Statut getStatut() { return statut; }
    public void setStatut(Statut statut) { this.statut = statut; }
    public Epic getEpic() { return epic; }
    public void setEpic(Epic epic) { this.epic = epic; }
    public User getAuthor() { return author; }
    public void setAuthor(User author) { this.author = author; }
    public Sprint getSprint() { return sprint; }
    public void setSprint(Sprint sprint) { this.sprint = sprint; }
    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks; }
    public String getConcernedActor() { return concernedActor; }

    public void setConcernedActor(String concernedActor) {
        this.concernedActor = concernedActor;
    }
}

