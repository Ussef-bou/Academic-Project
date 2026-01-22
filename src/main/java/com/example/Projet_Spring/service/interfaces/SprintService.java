package com.example.Projet_Spring.service.interfaces;

import com.example.Projet_Spring.dto.SprintRequestDTO;
import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.UserStory;

import java.util.List;

public interface SprintService {
    Sprint createSprint(SprintRequestDTO dto);
    Sprint updateSprint(Long id, SprintRequestDTO dto);
    void deleteSprint(Long id);
    Sprint getSprintById(Long id);
    List<Sprint> getAllSprints();
    UserStory addUserStoryToSprint(Long sprintId, Long userStoryId);
    List<UserStory> getUserStoriesInSprint(Long sprintId);
}
