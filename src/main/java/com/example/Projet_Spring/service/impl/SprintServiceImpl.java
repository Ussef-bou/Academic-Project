package com.example.Projet_Spring.service.impl;

import com.example.Projet_Spring.dto.SprintRequestDTO;
import com.example.Projet_Spring.model.ProductBacklog;
import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.SprintStatus;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.repository.SprintRepository;
import com.example.Projet_Spring.repository.UserStoryRepository;
import com.example.Projet_Spring.service.interfaces.ProductBacklogService;
import com.example.Projet_Spring.service.interfaces.SprintService;
import com.example.Projet_Spring.service.interfaces.UserStoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SprintServiceImpl implements SprintService {

    private final SprintRepository sprintRepository;
    private final ProductBacklogService productBacklogService;
    private final UserStoryRepository userStoryRepository;

    public SprintServiceImpl(SprintRepository sprintRepository,
                             ProductBacklogService productBacklogService,UserStoryRepository userStoryRepository) {
        this.sprintRepository = sprintRepository;
        this.productBacklogService = productBacklogService;
        this.userStoryRepository = userStoryRepository;
    }

    @Override
    public Sprint createSprint(SprintRequestDTO dto) {
        Sprint sprint = new Sprint();
        sprint.setNom(dto.getNom());
        sprint.setDescription(dto.getDescription());
        sprint.setDateDebut(dto.getDateDebut());
        sprint.setDateFin(dto.getDateFin());
        sprint.setStatut(SprintStatus.PLANNED); // par défaut
        ProductBacklog pb = productBacklogService.getById(dto.getProductBacklogId());
        sprint.setProductBacklog(pb);

        return sprintRepository.save(sprint);
    }

    @Override
    public Sprint updateSprint(Long id, SprintRequestDTO dto) {
        Sprint sprint = sprintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sprint non trouvé"));

        sprint.setNom(dto.getNom());
        sprint.setDescription(dto.getDescription());
        sprint.setDateDebut(dto.getDateDebut());
        sprint.setDateFin(dto.getDateFin());

        if (dto.getProductBacklogId() != null) {
            ProductBacklog pb = productBacklogService.getById(dto.getProductBacklogId());
            sprint.setProductBacklog(pb);
        }

        return sprintRepository.save(sprint);
    }
    @Override
    public UserStory addUserStoryToSprint(Long sprintId, Long userStoryId) {
        Sprint sprint = getSprintById(sprintId);
        UserStory us = userStoryRepository.findById(userStoryId)
                .orElseThrow(() -> new RuntimeException("UserStory non trouvée"));

        // Lier la US au Sprint
        us.setSprint(sprint);

        // Ajouter à la liste si besoin
        sprint.getUserStories().add(us);

        sprintRepository.save(sprint); // sauvegarder les changements du Sprint
        return userStoryRepository.save(us); // sauvegarder les changements de la US
    }

    @Override
    public List<UserStory> getUserStoriesInSprint(Long sprintId) {
        Sprint sprint = getSprintById(sprintId);
        return sprint.getUserStories();
    }

    @Override
    public void deleteSprint(Long id) {
        sprintRepository.deleteById(id);
    }

    @Override
    public Sprint getSprintById(Long id) {
        return sprintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sprint non trouvé"));
    }

    @Override
    public List<Sprint> getAllSprints() {
        return sprintRepository.findAll();
    }
}
