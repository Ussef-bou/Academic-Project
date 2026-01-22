package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.model.UserStory;
import com.example.Projet_Spring.service.interfaces.SprintBacklogService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sprint-backlog")
public class SprintBacklogController {

    private final SprintBacklogService sprintBacklogService;

    public SprintBacklogController(SprintBacklogService sprintBacklogService) {
        this.sprintBacklogService = sprintBacklogService;
    }

    // Ajouter une US au Sprint
    @PostMapping("/{sprintId}/user-stories/{userStoryId}")
    public ResponseEntity<UserStory> addUserStoryToSprint(
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {

        return ResponseEntity.ok(
                sprintBacklogService.addUserStoryToSprint(sprintId, userStoryId)
        );
    }

    // Retirer une US du Sprint
    @DeleteMapping("/{sprintId}/user-stories/{userStoryId}")
    public ResponseEntity<UserStory> removeUserStoryFromSprint(
            @PathVariable Long sprintId,
            @PathVariable Long userStoryId) {

        return ResponseEntity.ok(
                sprintBacklogService.removeUserStoryFromSprint(sprintId, userStoryId)
        );
    }
    @GetMapping("/{sprintId}/user-stories")
    public List<UserStory> getUserStories(@PathVariable Long sprintId) {
        return sprintBacklogService.getUserStoriesBySprint(sprintId);
    }

    @PatchMapping("/{sprintId}/user-stories/{userStoryId}/status")
    public UserStory updateUserStoryStatus(@PathVariable Long sprintId,
                                           @PathVariable Long userStoryId,
                                           @RequestParam String status) {
        return sprintBacklogService.updateUserStoryStatus(sprintId, userStoryId, status);
    }
}

