package com.example.Projet_Spring.service.interfaces;

import com.example.Projet_Spring.model.UserStory;

import java.util.List;

public interface SprintBacklogService {
    UserStory addUserStoryToSprint(Long sprintId, Long userStoryId);

    UserStory removeUserStoryFromSprint(Long sprintId, Long userStoryId);
    // Lister toutes les US d’un sprint
    List<UserStory> getUserStoriesBySprint(Long sprintId);

    // Changer le statut d’une US dans le sprint
    UserStory updateUserStoryStatus(Long sprintId, Long userStoryId, String status);
}
