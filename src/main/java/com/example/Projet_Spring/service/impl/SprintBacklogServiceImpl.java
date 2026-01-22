package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.SprintStatus;
import com.example.Projet_Spring.model.Statut;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.repository.SprintRepository;
import com.example.Projet_Spring.repository.UserStoryRepository;
import com.example.Projet_Spring.service.interfaces.SprintBacklogService;
import com.example.Projet_Spring.service.interfaces.SprintService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class SprintBacklogServiceImpl implements SprintBacklogService {

    private final SprintRepository sprintRepository;
    private final UserStoryRepository userStoryRepository;
    private final SprintService sprintService;

    public SprintBacklogServiceImpl(SprintRepository sprintRepository,
                                    UserStoryRepository userStoryRepository,SprintService sprintService) {
        this.sprintRepository = sprintRepository;
        this.userStoryRepository = userStoryRepository;
        this.sprintService = sprintService;
    }

    @Override
    public UserStory addUserStoryToSprint(Long sprintId, Long userStoryId) {

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint introuvable"));

        if (sprint.getStatut() != SprintStatus.ACTIVE &&
                sprint.getStatut() != SprintStatus.PLANNED) {
            throw new RuntimeException("Impossible d'ajouter une US à un sprint clôturé");
        }

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("User Story introuvable"));

        if (userStory.getSprint() != null) {
            throw new RuntimeException("User Story déjà assignée à un sprint");
        }

        if (userStory.getStatut() == Statut.DONE) {
            throw new RuntimeException("Impossible d'ajouter une US terminée");
        }
        if (!userStory.getProductBacklog().getId().equals(sprint.getProductBacklog().getId())) {
            throw new RuntimeException("Cette User Story n'appartient pas au Product Backlog du Sprint");
        }

        userStory.setSprint(sprint);

        return userStoryRepository.save(userStory);
    }

    @Override
    public UserStory removeUserStoryFromSprint(Long sprintId, Long userStoryId) {

        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new RuntimeException("Sprint introuvable"));

        if (sprint.getStatut() == SprintStatus.CLOSED) {
            throw new RuntimeException("Impossible de modifier un sprint clôturé");
        }

        UserStory userStory = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("User Story introuvable"));

        if (userStory.getSprint() == null ||
                !userStory.getSprint().getId().equals(sprintId)) {
            throw new RuntimeException("Cette US n'appartient pas à ce sprint");
        }

        userStory.setSprint(null);

        return userStoryRepository.save(userStory);
    }
    @Override
    public List<UserStory> getUserStoriesBySprint(Long sprintId) {
        Sprint sprint = sprintService.getSprintById(sprintId);
        return sprint.getUserStories();
    }

    @Override
    public UserStory updateUserStoryStatus(Long sprintId, Long userStoryId, String status) {
        UserStory us = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("UserStory non trouvée"));
        if (us.getSprint() == null || !us.getSprint().getId().equals(sprintId)) {
            throw new RuntimeException("Cette US n'appartient pas à ce sprint");
        }

        try {
            Statut newStatus = Statut.valueOf(status.toUpperCase());
            us.setStatut(newStatus);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Statut invalide : TO_DO, IN_PROGRESS, DONE");
        }

        return userStoryRepository.save(us);
    }
}

