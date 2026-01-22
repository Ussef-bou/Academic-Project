package com.example.Projet_Spring.controller;

import com.example.Projet_Spring.dto.SprintProgressDTO;
import com.example.Projet_Spring.service.interfaces.SprintProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sprints")
public class SprintProgressController {

    private final SprintProgressService sprintProgressService;

    public SprintProgressController(SprintProgressService sprintProgressService) {
        this.sprintProgressService = sprintProgressService;
    }

    @GetMapping("/{sprintId}/progress")
    public ResponseEntity<SprintProgressDTO> getProgress(
            @PathVariable Long sprintId) {

        return ResponseEntity.ok(
                sprintProgressService.getSprintProgress(sprintId)
        );
    }
}

