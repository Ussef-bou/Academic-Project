package com.example.Projet_Spring.service.interfaces;

import com.example.Projet_Spring.dto.UserStoryRequestDTO;
import com.example.Projet_Spring.model.UserStory;

import java.util.List;

public interface UserStoryService {


    UserStory createUserStory(UserStoryRequestDTO dto);


    UserStory updateUserStory(Long id, UserStoryRequestDTO dto);


    void deleteUserStory(Long id);


    UserStory getUserStoryById(Long id);

    // Récupère toutes les US
    List<UserStory> getAllUserStories();

    // Filtrage par auteur
    List<UserStory> getUserStoriesByAuthor(Long authorId);

    // Filtrage par Epic
    List<UserStory> getUserStoriesByEpic(Long epicId);
    UserStory createUserStoryInBacklog(Long backlogId, UserStoryRequestDTO dto);
    // Filtrage par acteur concerné (ex: extrait après "tant que")
    List<UserStory> getUserStoriesByConcernedActor(String actor);
}
