package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.SprintRequestDTO;
import com.example.Projet_Spring.dto.SprintResponseDTO;
import com.example.Projet_Spring.dto.UserStoryInSprintDTO;
import com.example.Projet_Spring.dto.UserStoryResponseDTO;
import com.example.Projet_Spring.mapper.UserStoryMapper;
import com.example.Projet_Spring.model.Sprint;
import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.service.interfaces.SprintService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/sprints")
public class SprintController {

    private final SprintService sprintService;
    private final UserStoryMapper userStoryMapper;

    public SprintController(SprintService sprintService, UserStoryMapper userStoryMapper) {
        this.sprintService = sprintService;
        this.userStoryMapper = userStoryMapper;
    }
    @PreAuthorize("hasRole('SCRUM_MASTER')")
    @PostMapping
    public SprintResponseDTO createSprint(@RequestBody SprintRequestDTO dto) {
        Sprint sprint = sprintService.createSprint(dto);
        return mapToDTO(sprint);
    }

    @PutMapping("/{id}")
    public SprintResponseDTO updateSprint(@PathVariable Long id, @RequestBody SprintRequestDTO dto) {
        Sprint sprint = sprintService.updateSprint(id, dto);
        return mapToDTO(sprint);
    }
    @PreAuthorize("hasRole('SCRUM_MASTER')")
    @PostMapping("/{id}/user-stories")
    public UserStoryResponseDTO addUserStoryToSprint(
            @PathVariable Long id,
            @RequestBody UserStoryInSprintDTO dto) {
        UserStory us = sprintService.addUserStoryToSprint(id, dto.getUserStoryId());
        return userStoryMapper.toResponseDTO(us); // Mapper avec MapStruct ou manuel
    }

    @GetMapping("/{id}/user-stories")
    public List<UserStoryResponseDTO> getUserStoriesInSprint(@PathVariable Long id) {
        return sprintService.getUserStoriesInSprint(id).stream()
                .map(userStoryMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deleteSprint(@PathVariable Long id) {
        sprintService.deleteSprint(id);
    }

    @GetMapping("/{id}")
    public SprintResponseDTO getSprint(@PathVariable Long id) {
        Sprint sprint = sprintService.getSprintById(id);
        return mapToDTO(sprint);
    }

    @GetMapping
    public List<SprintResponseDTO> getAllSprints() {
        return sprintService.getAllSprints().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private SprintResponseDTO mapToDTO(Sprint sprint) {
        SprintResponseDTO dto = new SprintResponseDTO();
        dto.setId(sprint.getId());
        dto.setNom(sprint.getNom());
        dto.setDescription(sprint.getDescription());
        dto.setDateDebut(sprint.getDateDebut());
        dto.setDateFin(sprint.getDateFin());
        dto.setStatut(sprint.getStatut());
        dto.setProductBacklogId(sprint.getProductBacklog().getId());
        return dto;
    }
}
