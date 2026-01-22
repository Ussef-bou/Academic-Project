package com.example.Projet_Spring.service.interfaces;

import com.example.Projet_Spring.dto.ProductBacklogRequestDTO;
import com.example.Projet_Spring.dto.UserStoryInBacklogDTO;
import com.example.Projet_Spring.model.ProductBacklog;
import com.example.Projet_Spring.model.UserStory;

import java.util.List;

public interface ProductBacklogService {

    // Créer un Product Backlog à partir d'un DTO
    ProductBacklog create(ProductBacklogRequestDTO dto);

    // Mettre à jour un Product Backlog avec un DTO
    ProductBacklog update(Long id, ProductBacklogRequestDTO dto);
    UserStory createUserStoryInBacklog(Long backlogId, UserStoryInBacklogDTO dto);
    // Récupérer un Product Backlog par son id
    ProductBacklog getById(Long id);
    List<UserStory> getUserStories(Long productBacklogId);

    List<UserStory> getUserStoriesSortedByPriority(Long productBacklogId);
    // Récupérer tous les Product Backlogs
    List<ProductBacklog> getAll();

    // Supprimer un Product Backlog par son id
    void delete(Long id);
}
